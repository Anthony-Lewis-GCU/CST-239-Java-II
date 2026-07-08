package main.java.storefront.database;


import main.java.storefront.products.Weapon;
import main.java.storefront.products.Armor;
import main.java.storefront.products.Health;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Handles JSON-based persistence for the storefront inventory.
 * <p>
 * Provides methods to save and load arrays of Weapons, Armor, and Health items.
 * Ensures the database folder exists and uses Jackson's ObjectMapper for serialization.
 * </p>
 */
public class JsonDB {
    
    /** Jackson ObjectMapper for JSON serialization/deserialization */
    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    /** Folder where JSON database files are stored */
    private static final String DATABASE_FOLDER = "./databases";

    /** Default constructor (not used but included for completeness) */
    public JsonDB() {
    }
    
    /**
     * Ensures that the database folder exists.
     * <p>
     * Creates the folder if it does not already exist to prevent
     * FileNotFoundExceptions when saving JSON files.
     * </p>
     */
    public static void ensureFolderExists() {
        File folder = new File(DATABASE_FOLDER);
        if (!folder.exists()) {
            // Create the folder and any necessary parent directories
            folder.mkdirs();
        }
    }

    // ----------------- Weapons -----------------

    /**
     * Saves an array of Weapon objects to a JSON file.
     * 
     * @param weapons Array of Weapon objects to save
     * @param filename Name of the JSON file
     * @throws IOException If an I/O error occurs during saving
     */
    public static void saveWeapons(Weapon[] weapons, String filename) throws IOException {
        // Ensure the database folder exists before writing
        ensureFolderExists();
        // Write JSON with pretty-print formatting
        objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File(DATABASE_FOLDER, filename), weapons);
    }

    /**
     * Loads an array of Weapon objects from a JSON file.
     * 
     * @param filename Name of the JSON file
     * @return Array of Weapon objects
     * @throws IOException If the file cannot be read
     */
    public static Weapon[] loadWeapons(String filename) throws IOException {
        // Ensure the database folder exists before reading
        ensureFolderExists();
        // Read and deserialize JSON into a Weapon array
        return objectMapper.readValue(new File(DATABASE_FOLDER, filename), Weapon[].class);
    }

    // ----------------- Armor -----------------

    /**
     * Saves an array of Armor objects to a JSON file.
     * 
     * @param armor Array of Armor objects to save
     * @param filename Name of the JSON file
     * @throws IOException If an I/O error occurs during saving
     */
    public static void saveArmor(Armor[] armor, String filename) throws IOException {
        ensureFolderExists();
        objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File(DATABASE_FOLDER, filename), armor);
    }

    /**
     * Loads an array of Armor objects from a JSON file.
     * 
     * @param filename Name of the JSON file
     * @return Array of Armor objects
     * @throws IOException If the file cannot be read
     */
    public static Armor[] loadArmor(String filename) throws IOException {
        ensureFolderExists();
        return objectMapper.readValue(new File(DATABASE_FOLDER, filename), Armor[].class);
    }

    // ----------------- Health -----------------

    /**
     * Saves an array of Health objects to a JSON file.
     * 
     * @param healthItems Array of Health objects to save
     * @param filename Name of the JSON file
     * @throws IOException If an I/O error occurs during saving
     */
    public static void saveHealthItems(Health[] healthItems, String filename) throws IOException {
        ensureFolderExists();
        objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File(DATABASE_FOLDER, filename), healthItems);
    }

    /**
     * Loads an array of Health objects from a JSON file.
     * 
     * @param filename Name of the JSON file
     * @return Array of Health objects
     * @throws IOException If the file cannot be read
     */
    public static Health[] loadHealthItems(String filename) throws IOException {
        ensureFolderExists();
        return objectMapper.readValue(new File(DATABASE_FOLDER, filename), Health[].class);
    }
}