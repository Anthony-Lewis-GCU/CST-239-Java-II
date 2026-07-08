package main.java.storefront.network;

import main.java.storefront.database.JsonConfig;
import main.java.storefront.inventory.InventoryManager;
import main.java.storefront.products.CombatGear;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;

/**
 * StoreFrontServer runs in the background of the Store Front application,
 * processing admin commands ('U' and 'R') over the local network.
 */
public class StoreFrontServer extends Thread {

    private static final int PORT = 5555;
    private final InventoryManager inventory;
    private final Object startLock = new Object();
    private boolean started = false;

    public StoreFrontServer(InventoryManager inventory) {
    	this.inventory = inventory;
    	
    }

    @Override
    public void run() {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            // Notify that the server has successfully started
            synchronized (startLock) {
                started = true;
                startLock.notifyAll();
            }

            System.out.println("Store Front server running on port " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                new Thread(() -> handleClient(clientSocket)).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleClient(Socket socket) {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            String command = in.readLine();

            if ("U".equalsIgnoreCase(command)) {
                String jsonPayload = in.readLine();

                // Correct polymorphic deserialization for array elements
                CombatGear[] products = JsonConfig.MAPPER.readValue(jsonPayload, CombatGear[].class);

                inventory.updateInventory(List.of(products));
                out.println("OK");

            } else if ("R".equalsIgnoreCase(command)) {
                List<CombatGear> currentInventory = inventory.viewProducts();
                String jsonResponse = JsonConfig.MAPPER
                    .writerFor(JsonConfig.MAPPER.getTypeFactory()
                        .constructCollectionType(List.class, CombatGear.class))
                    .writeValueAsString(currentInventory);
                out.println(jsonResponse);  // <-- send it to client
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // Call this from main thread to wait until server is ready
    public void waitUntilStarted() {
        synchronized (startLock) {
            while (!started) {
                try {
                    startLock.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}