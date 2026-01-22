import javax.swing.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ProductReader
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

                System.out.printf("%-10s %-15s %-20s %-10s%n",
                        "ID#", "Name", "Description", "Cost");
                System.out.println("==========================================================");

                while (inFile.hasNextLine())
                {
                    line = inFile.nextLine();
                    fields = line.split(",");

                    String id = fields[0].trim();
                    String name = fields[1].trim();
                    String description = fields[2].trim();
                    double cost = Double.parseDouble(fields[3].trim());

                    System.out.printf("%-10s %-15s  %-20s %-10f%n",
                            id, name, description, cost);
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