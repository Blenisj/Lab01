import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

public class ProductGenerator {
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        Product prod;
        ArrayList<Product> recs = new ArrayList<>();

        String ID = "";
        String name = "";
        String description = "";
        double cost = 0;
        String rec;
        boolean done = false;

        do {

            ID = SafeInput.getNonZeroLenString(in, "Enter the ID");
            name = SafeInput.getNonZeroLenString(in, "Enter product Name");
            description = SafeInput.getNonZeroLenString(in, "Enter product Description");
            cost = SafeInput.getRangedDouble(in, "Enter Product cost:", 0, 9999999);

            prod = new Product (ID, name, description, cost);

            recs.add(prod);

            done = SafeInput.getYNConfirm(in, "Are you done");
        }while(!done);

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "\\src\\ProductData.txt");

        try
        {

            OutputStream out =
                    new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer =
                    new BufferedWriter(new OutputStreamWriter(out));

            for(Product r : recs)
            {
                writer.write(r.toCSVDataString(), 0, r.toCSVDataString().length());

                writer.newLine();

            }
            writer.close();
            System.out.println("Data file written!");
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }

    }
}