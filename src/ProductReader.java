import javax.swing.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class ProductReader {

    public static void main(String[] args) {

        JFileChooser chooser = new JFileChooser(".");
        Scanner inFile;
        String line;
        String[] fields;

        ArrayList<Product> products = new ArrayList<>();

        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();

            try {
                inFile = new Scanner(selectedFile);

                System.out.printf("%-10s %-15s %-20s %-10s%n",
                        "ID#", "Name", "Description", "Cost");
                System.out.println("==========================================================");

                while (inFile.hasNextLine()) {
                    line = inFile.nextLine();
                    fields = line.split(",");

                    if (fields.length < 4) {
                        System.out.println("Skipping invalid line: " + line);
                        continue;
                    }

                    String id = fields[0].trim();
                    String name = fields[1].trim();
                    String description = fields[2].trim();
                    double cost;

                    try {
                        cost = Double.parseDouble(fields[3].trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Skipping line with invalid cost: " + line);
                        continue;
                    }

                    Product p = new Product(id, name, description, cost);

                    products.add(p);

                    System.out.printf("%-10s %-15s %-20s %-10.2f%n",
                            p.getID(), p.getName(), p.getDescription(), p.getCost());
                }

                inFile.close();

                System.out.println("\n--- JSON Representation ---");
                for (Product p : products) {
                    System.out.println(p.toJSONDataString());
                }

                System.out.println("\n--- XML Representation ---");
                for (Product p : products) {
                    System.out.println(p.toXMLDataString());
                }

            } catch (FileNotFoundException e) {
                System.out.println("File not found.");
            }

        } else {
            System.out.println("No file selected.");
        }
    }
}
