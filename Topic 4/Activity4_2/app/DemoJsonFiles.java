package app;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.File;

import com.fasterxml.jackson.databind.ObjectMapper;

public class DemoJsonFiles {
	/**
	 * Default constructor for the DemoJsonFiles class.
	 * <p>
	 * This constructor initializes a new instance of the DemoJsonFiles class.
	 * Currently, no special initialization is performed.
	 */
	public DemoJsonFiles() {
		// This code is only present to prevent Warnings in JavaDoc Generation
		// and is not used in this program...
	}
	
    private static void clearSavedFile(String filename, boolean append) {
    	File file = new File(filename);
    	
    	try (FileWriter fwClear = new FileWriter(file, append)) {
            // Opening with append = false truncates/clears the file
        } catch (IOException e) {
            System.err.println("Error clearing file: " + e.getMessage());
            e.printStackTrace();
        }
    }
	
	private static void saveToFile(String filename, Car car, boolean append) {
        PrintWriter pw = null;
        
        try {
        	
            File file = new File(filename);
            
            
            FileWriter fw = new FileWriter(file, append);
            pw = new PrintWriter(fw);
            
            

            ObjectMapper objectMapper = new ObjectMapper();
            String json = objectMapper.writeValueAsString(car);
            pw.println(json);
        } catch (Exception e) {
            System.err.println("Error saving to file: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (pw != null) {
                pw.close();
            }
        }
    }

    
    private static ArrayList<Car> readFromFile(String filename) {
        ArrayList<Car> cars = new ArrayList<>();
        Scanner scnr = null;

        try {
            File file = new File(filename);
            scnr = new Scanner(file);

            while (scnr.hasNext()) {
                String json = scnr.nextLine();
                ObjectMapper objectMapper = new ObjectMapper();
                Car car = objectMapper.readValue(json, Car.class);
                cars.add(car);
            }
        } catch (Exception e) {
            System.err.println("Error reading from file: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (scnr != null) {
                scnr.close();
            }
        }

        return cars;
    }
    
    private static void ensureFolderExists(String filePath) {
    	File file = new File(filePath);
        File parentFolder = file.getAbsoluteFile().getParentFile(); // resolve absolute path

        if (parentFolder != null && !parentFolder.exists()) {
            boolean created = parentFolder.mkdirs();
            if (created) {
                System.out.println("Created folder: " + parentFolder.getAbsolutePath());
            } else {
                System.out.println("Failed to create folder: " + parentFolder.getAbsolutePath());
            }
        }
    }
	
	public static void main(String[] args) {
		// Create some Cars using an array
        // Discussion: Why is a List better to use than an array?
        Car[] cars = new Car[5];
        cars[0] = new Car(2018, "Ford", "Mustang", 0, 1.5d);
        cars[1] = new Car(2018, "Chevy", "Malibu", 1000, 1.5d);
        cars[2] = new Car(2019, "Toyota", "Camry", 2000, 1.5d);
        cars[3] = new Car(2018, "Toyota", "Avalon", 90000, 2.5d);
        cars[4] = new Car(2010, "GMC", "Silverado", 10000, 3.5d);

        
        // Validate the filepath for the json file
        ensureFolderExists("./json/out.json");
        
        // Clears the file from previous runs to ensure no duplicate data in json
        clearSavedFile("./json/out.json", false);
        
        // Write the Cars to a file as JSON
        for (int x = 0; x < cars.length; x++) {
            // Write Car to a file as JSON
            DemoJsonFiles.saveToFile("./json/out.json", cars[x], true);
        }

        // Read the Cars from the file and print out
        ArrayList<Car> carsList = DemoJsonFiles.readFromFile("./json/out.json");
        for (Car car : carsList) {
            String text = Integer.toString(car.getYear()) + "," +
                          car.getMake() + "," +
                          car.getModel() + "," +
                          Integer.toString((int)car.getOdometer()) + "," +
                          Double.toString(car.getEngineLiters());
            System.out.println(text);
        }
	}
}
