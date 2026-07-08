package app;

// Package Import Statements 
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.IOException; 

/**
 * The FilePlay program demonstrates basic file input/output in Java.
 * It reads content from a source file and copies it to a destination file,
 * handling possible errors such as file not found or I/O issues.
 * <p>
 * This class contains:
 * <ul>
 *     <li>A default constructor</li>
 *     <li>The main method which calls the copyFile method and handles error codes</li>
 *     <li>The copyFile method which performs file copying using buffered streams</li>
 * </ul>
 */
public class FilePlay {

    /**
     * Default constructor for the FilePlay class.
     * <p>
     * This constructor initializes a new instance of the FilePlay class.
     * Currently, no special initialization is performed.
     */
    public FilePlay() {
        // No initialization code required
    }
    
    /**
     * The entry point of the program.
     * <p>
     * Calls the {@link #copyFile(String, String)} method to copy a file
     * and prints a message based on the returned error code.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        // Call the copyFile method to copy content from InUsers.txt to OutFile.txt
        int error = copyFile("./files/InUsers.txt", "./files/OutFile.txt");

        // Handle the result of the file copy operation based on the returned error code
        switch (error) {
            case 0:
                // Operation was successful
                System.out.println("File was copied successfully!");
                break;
            case -1:
                // Input file could not be opened (File Not Found)
                System.out.println("File could not be opened (File Not Found).");
                break;
            case -2:
                // Some other I/O error occurred while copying the file
                System.out.println("File I/O error.");
                break;
            default:
                // Catch-all for any unexpected error codes
                System.out.println("Unknown error.");
        }
    }

    /**
     * Copies the content from the specified input file to the specified output file.
     * <p>
     * Uses {@link BufferedReader} and {@link BufferedWriter} to read and write one character at a time.
     * Handles specific exceptions for file not found or general I/O issues and returns appropriate
     * error codes.
     *
     * <p>Return values:
     * <ul>
     *     <li>0: Successful copy</li>
     *     <li>-1: Input file not found</li>
     *     <li>-2: General I/O error during reading or writing</li>
     * </ul>
     *
     * @param inFileName  the path to the input/source file
     * @param outFileName the path to the output/destination file
     * @return an integer error code representing the result of the copy operation
     */
    private static int copyFile(String inFileName, String outFileName) {

        BufferedReader in = null;
        BufferedWriter out = null;

        try {
            // Attempt to open the input file for reading
            try {
                in = new BufferedReader(new FileReader(inFileName));
            } catch (FileNotFoundException e) {
                // Input file was not found; print stack trace and return error code -1
                e.printStackTrace();
                return -1;
            }

            // Attempt to open the output file for writing
            try {
                out = new BufferedWriter(new FileWriter(outFileName));
            } catch (IOException e) {
                // Could not open or create output file; print stack trace and return error code -2
                e.printStackTrace();
                return -2;
            }

         // Read each full line from the input file until there are no more lines
            String line;
            while ((line = in.readLine()) != null) {

                // Split the line into separate fields using '|' as the delimiter
                // Example: "John|Doe|25" → ["Name is John Doe of age 25"]
                String[] cells = line.split("\\|");

                // Write a formatted sentence to the output file using the extracted fields
                // System.lineSeparator() ensures the correct newline for the operating system
                out.write(String.format("Name is %s %s of age %s%s",
                        cells[0], cells[1], cells[2], System.lineSeparator()));
            }

            // Successfully copied the file
            return 0; 

        } catch (IOException e) {
            // Handle any other I/O exceptions during read/write operations
            e.printStackTrace();
            return -2;

        } finally {
            // Ensure both input and output streams are closed to free resources
            try {
                if (in != null) in.close();
                if (out != null) out.close();
            } catch (IOException e) {
                // Handle exceptions that may occur while closing streams
                e.printStackTrace();
            }
        }
    }
}