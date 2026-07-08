package main.java.storefront.network;

import main.java.storefront.database.JsonConfig;
import main.java.storefront.products.CombatGear;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.List;

/**
 * Handles sending admin commands to the Store Front server.
 */
public class AdminService {

    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 5555;

    public AdminService() {
    	// No default initialization required..
    }

    public boolean sendUpdateCommand(List<CombatGear> products) {
        try {
        	String jsonPayload = JsonConfig.MAPPER
        		    .writerFor(JsonConfig.MAPPER.getTypeFactory()
        		        .constructCollectionType(List.class, CombatGear.class))
        		    .writeValueAsString(products);
            return sendUpdateCommand(jsonPayload);
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean sendUpdateCommand(String jsonPayload) {
        try (Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
            out.println("U");
            out.println(jsonPayload);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<CombatGear> sendRetrieveCommand() {
        try (Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            out.println("R");

            String jsonResponse = in.readLine();
            if (jsonResponse == null || jsonResponse.isEmpty()) return List.of();

            CombatGear[] products = JsonConfig.MAPPER
            	    .readValue(jsonResponse, CombatGear[].class);
            return List.of(products);

        } catch (IOException e) {
            e.printStackTrace();
            return List.of(); 
        }
    }
}