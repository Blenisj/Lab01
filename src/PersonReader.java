import javax.swing.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class PersonReader
{
    public static void main(String[] args)
    {
        JFileChooser chooser = new JFileChooser(".");
        Scanner inFile;
        String line;
        String[] fields;

        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION)
        {
            File selectedFile = chooser.getSelectedFile();

            try
            {
                inFile = new Scanner(selectedFile);

                System.out.printf("%-10s %-15s %-15s %-8s %-6s%n",
                        "ID#", "Firstname", "Lastname", "Title", "YOB");
                System.out.println("==========================================================");

                while (inFile.hasNextLine())
                {
                    line = inFile.nextLine();
                    fields = line.split(",");

                    String id = fields[0].trim();
                    String firstName = fields[1].trim();
                    String lastName = fields[2].trim();
                    String title = fields[3].trim();
                    int yob = Integer.parseInt(fields[4].trim());

                    System.out.printf("%-10s %-15s %-15s %-8s %-6d%n",
                            id, firstName, lastName, title, yob);
                }

                inFile.close();
            }
            catch (FileNotFoundException e)
            {
                System.out.println("File not found.");
            }
        }
        else
        {
            System.out.println("No file selected.");
        }
    }
}