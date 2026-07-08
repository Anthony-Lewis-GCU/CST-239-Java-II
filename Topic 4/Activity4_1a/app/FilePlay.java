package app;

// Package Import Statements
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * The FilePlay program demonstrates basic file I/O in Java.
 * It reads content from a source file and copies it to a destination file,
 * handling possible errors such as file not found or I/O issues.
 * 
 * <p>This program contains two main components:
 * <ul>
 *   <li>The {@link #main(String[])} method, which calls the copyFile method and reports the result.</li>
 *   <li>The {@link #copyFile(String, String)} method, which performs the actual file copying.</li>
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
		// No initialization code Necessary
	}
	
    /**
     * The entry point of the program.
     * Calls the {@link #copyFile(String, String)} method to copy a file and
     * handles the returned error codes by printing a corresponding message.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        // Call the copyFile method to copy contents from InUsers.txt to OutFile.txt
        // The method returns an error code indicating success or type of failure
        int error = copyFile("./files/InUsers.txt", "./files/OutFile.txt");

        // Handle the result of the file copy operation based on the returned error code
        switch (error) {
            case 0:
                // Operation was successful
                System.out.println("File was copied successfully!");
                break;
            case -1:
                // Input file could not be opened (File not found)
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
     * Uses FileReader and FileWriter to read and write one character at a time.
     *
     * <p>Returns error codes based on the outcome of the operation:
     * <ul>
     *   <li>0: Successful copy</li>
     *   <li>-1: Input file not found</li>
     *   <li>-2: General I/O error while reading or writing</li>
     * </ul>
     *
     * @param inFileName  the path to the input/source file
     * @param outFileName the path to the output/destination file
     * @return an integer error code representing the result of the copy operation
     */
    private static int copyFile(String inFileName, String outFileName) {

        FileReader in = null;
        FileWriter out = null;

        try {
            // Attempt to open the input file for reading
            try {
                in = new FileReader(inFileName);
            } catch (FileNotFoundException e) {
                // Input file was not found, print stack trace and return error code -1
                e.printStackTrace();
                return -1;
            }

            // Attempt to open the output file for writing
            try {
                out = new FileWriter(outFileName);
            } catch (IOException e) {
                // Could not open or create output file, print stack trace and return error code -2
                e.printStackTrace();
                return -2;
            }

            // Read the first character from the input file
            int c = in.read();

            // Continue reading characters until end of file is reached (-1)
            while (c != -1) {
                // Write the character to the output file
                out.write(c);
                // Read the next character
                c = in.read();
            }

            // Successfully copied the file
            return 0;

        } catch (IOException e) {
            // Handle any other I/O exceptions during reading/writing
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