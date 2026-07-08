package app;

// Package 
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * The FilePlay program demonstrates basic file input and output (I/O) in Java.
 * <p>
 * This version of the program removes internal exception handling from the
 * {@link #copyFile(String, String)} method and instead uses the <code>throws</code>
 * clause to pass exceptions up to the caller. The main method now handles
 * file-related exceptions directly, displaying meaningful runtime messages.
 * </p>
 *
 * Program Responsibilities:
 * <ul>
 *   <li>Open and read from an input text file</li>
 *   <li>Process and format each line of input</li>
 *   <li>Write the formatted content to an output text file</li>
 *   <li>Demonstrate exception propagation using throws</li>
 *   <li>Ensure proper resource cleanup using a finally block</li>
 * </ul>
 */
public class FilePlay { 

    /**
     * Default constructor for the FilePlay class.
     * <p>
     * Currently does not perform any initialization, but is kept for completeness
     * and future expansion.
     * </p>
     */
    public FilePlay() { }

    /**
     * The entry point of the program.
     * 
     * This method calls {@link #copyFile(String, String)} to perform file copying.
     * Since copyFile now throws exceptions instead of handling them internally,
     * main wraps the call with try/catch blocks to handle:
     * <ul>
     *     <li>{@link FileNotFoundException} — when the input file does not exist</li>
     *     <li>{@link IOException} — when other read/write errors occur</li>
     * </ul>
     *
     * @param args command-line arguments (not used in this program)
     */
    public static void main(String[] args) {

        try {
            // Attempt to copy the specified input file to the specified output file
            copyFile("./files/InUsers.txt", "./files/OutFile.txt");

            // If no exceptions were thrown, file copy succeeded
            System.out.println("File was copied successfully!");

        } catch (FileNotFoundException e) {
            // This block executes if the input file is missing or cannot be located
            System.out.println("Error: Input file not found.");

        } catch (IOException e) {
            // This block handles any general I/O errors such as write failures,
            // permission issues, or unexpected read/write interruptions
            System.out.println("Error: A file I/O problem occurred.");

        }
    }

    /**
     * Copies the contents of one file into another, line by line.
     * <p>
     * This method demonstrates how to use the <code>throws</code> keyword to
     * propagate exceptions rather than handling them internally.
     * </p>
     *
     * <p>Behavior:</p>
     * <ul>
     *     <li>Opens the input file for reading using a {@link BufferedReader}</li>
     *     <li>Opens/creates the output file using a {@link BufferedWriter}</li>
     *     <li>Reads each line until EOF, splits fields on the '|' delimiter,
     *         and writes formatted text to the output file</li>
     *     <li>Ensures that both input and output streams close properly
     *         in a <code>finally</code> block</li>
     * </ul>
     *
     * @param inFileName  the file path of the source file to be read
     * @param outFileName the file path of the destination file to be written
     * @throws FileNotFoundException if the input file cannot be opened
     * @throws IOException if any other input/output error occurs during file reading or writing
     */
    private static void copyFile(String inFileName, String outFileName)
            throws FileNotFoundException, IOException {

        BufferedReader in = null;     // Reader for the input file
        BufferedWriter out = null;    // Writer for the output file

        try {
            // Open the input file for reading; may throw FileNotFoundException
            in = new BufferedReader(new FileReader(inFileName));

            // Open or create the output file for writing; may throw IOException
            out = new BufferedWriter(new FileWriter(outFileName));

            // Read each full line from the input file until there are no more lines
            String line;
            while ((line = in.readLine()) != null) {

                // Split the line into fields using '|' as the delimiter
                // Example: "John|Doe|25" → ["John", "Doe", "25"]
                String[] cells = line.split("\\|");

                // Write a formatted output string to the destination file
                // Includes OS-correct newline via System.lineSeparator()
                out.write(String.format(
                        "Name is %s %s of age %s%s",
                        cells[0], cells[1], cells[2], System.lineSeparator()
                ));
            }

        } finally {
            // Cleanup logic: ensure input reader is closed if it was opened
            if (in != null) {
                in.close();  // May throw IOException, which is allowed due to method's throws clause
            }

            // Ensure output writer is closed if it was opened
            if (out != null) {
                out.close(); // Ensures all written text is flushed properly
            }
        }
    }
}