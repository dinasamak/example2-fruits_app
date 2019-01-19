package fuitsApp;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Main application class for managing a fruit dictionary.
 * Allows users to search fruits by color or get color suggestions for fruit names.
 */
public class App {

    // List to store fruit objects parsed from the input file
    static ArrayList<fruit> fruitsArray = new ArrayList<fruit>();

    /**
     * Reads fruit data from "input.txt" file.
     * Each line should be in the format: fruitName:color1,color2,...
     * Populates the fruitsArray with fruit objects.
     *
     * @throws IOException if the file cannot be read
     */
    public static void fileReader() throws IOException {
        FileReader in = new FileReader("input.txt");
        BufferedReader br = new BufferedReader(in);
        String line;

        // Read each line and parse fruit name and colors
        while ((line = br.readLine()) != null) {
            fruit readFruit = new fruit();
            String lineArray[] = line.split(":"); // Split into name and color list
            readFruit.setFuitName(lineArray[0]);

            // Parse individual colors from comma-separated list
            int start = 0;
            for (int i = 0; i < lineArray[1].length(); i++) {
                if (lineArray[1].charAt(i) == ',') {
                    readFruit.addColor(lineArray[1].substring(start, i));
                    start = i + 1;
                }
            }
            // Add the last color after the final comma
            readFruit.addColor(lineArray[1].substring(start));

            // Add the fruit to the array
            fruitsArray.add(readFruit);
        }
    }

    /**
     * Main method that runs the interactive console application.
     * Users can search by "color", "fruit", or type "exit" to quit.
     *
     * @param args command-line arguments (not used)
     * @throws IOException if file reading fails
     */
    public static void main(String[] args) throws IOException {
        fileReader(); // Load fruit data from file

        Scanner input = new Scanner(System.in);
        boolean exit = false;

        // Main loop for user interaction
        while (!exit) {
            String type = input.next(); // Read command

            switch (type) {
                case "color":
                    // Search fruits by color
                    String color = input.next();
                    for (fruit test : fruitsArray) {
                        for (int i = 0; i < test.getFruitColors().size(); i++) {
                            if (test.getFruitColors().get(i).equalsIgnoreCase(color)) {
                                System.out.println("-" + test.getFruitName());
                            }
                        }
                    }
                    break;

                case "fruit":
                    // Search fruit by name and suggest similar names if not found
                    String fruit = input.next();
                    boolean flag = true;
                    for (fruit test : fruitsArray) {
                        if (test.getFruitName().equalsIgnoreCase(fruit)) {
                            System.out.println(fruit + " is found in the dictionary");
                            System.out.print("Its colors are: [ ");
                            for (int i = 0; i < test.getFruitColors().size(); i++) {
                                System.out.print(test.getFruitColors().get(i) + " ");
                            }
                            System.out.println("]");
                        } else if (test.getFruitName().toLowerCase().contains(fruit.toLowerCase())) {
                            if (flag) {
                                flag = false;
                                System.out.println(fruit + " is NOT found in the dictionary");
                                System.out.println("Suggestions:");
                            }
                            System.out.println("-" + test.getFruitName());
                        }
                    }
                    break;

                case "exit":
                    // Exit the application
                    exit = true;
                    break;

                default:
                    // Handle invalid commands
                    System.out.println("Incorrect entry");
                    break;
            }
        }
    }
}
