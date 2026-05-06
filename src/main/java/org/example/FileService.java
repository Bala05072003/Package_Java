package org.example;

import java.io.*;

/**
 * Handles saving and clearing calculator output to a local text file.
 */
public class FileService {

    /**
     * Appends a line of result text to the output file.
     *
     * @param text the text to save in the output file
     */
    public static void save(String text) {

        try (FileWriter fw = new FileWriter("output.txt", true)) {
            fw.write(text + "\n");
        } catch (IOException e) {
            System.out.println("File Error");
        }
    }

    /**
     * Clears the output file contents.
     */
    public static void clearFile() {
        try (FileWriter fw = new FileWriter("output.txt")) {
            fw.write("");
        } catch (Exception e) {
            // ignored intentionally
        }
    }

}