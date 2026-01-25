import javax.swing.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class PersonReader {

    public static void main(String[] args) {

        JFileChooser chooser = new JFileChooser(".");
        Scanner inFile;
        String line;
        String[] fields;

        ArrayList<Person> persons = new ArrayList<>();

        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();

            try {
                inFile = new Scanner(selectedFile);

                System.out.printf("%-10s %-15s %-15s %-8s %-6s%n",
                        "ID#", "Firstname", "Lastname", "Title", "YOB");
                System.out.println("==========================================================");

                while (inFile.hasNextLine()) {
                    line = inFile.nextLine();
                    fields = line.split(",");

                    String id = fields[0].trim();
                    String firstName = fields[1].trim();
                    String lastName = fields[2].trim();
                    String title = fields[3].trim();
                    int yob = Integer.parseInt(fields[4].trim());

                    Person p = new Person(id, firstName, lastName, title, yob);

                    persons.add(p);

                    System.out.printf("%-10s %-15s %-15s %-8s %-6d%n",
                            p.getIDNum(), p.getFirstName(), p.getLastName(), p.getTitle(), p.getYOB());
                }

                inFile.close();

                System.out.println("\n--- JSON Representation ---");
                for (Person p : persons) {
                    System.out.println(p.toJSONDataString());
                }

                System.out.println("\n--- XML Representation ---");
                for (Person p : persons) {
                    System.out.println(p.toXMLDataString());
                }

            } catch (FileNotFoundException e) {
                System.out.println("File not found.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number in CSV file.");
            }

        } else {
            System.out.println("No file selected.");
        }
    }
}
