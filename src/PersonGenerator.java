import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

public class PersonGenerator {
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        Person perp;
        ArrayList<Person> recs = new ArrayList<>();

        String id;
        String firstName;
        String lastName;
        String title;
        int yob;
        String rec;
        boolean done = false;

        do {

            id = SafeInput.getNonZeroLenString(in, "Enter the ID");
            firstName = SafeInput.getNonZeroLenString(in, "Enter the first name");
            lastName = SafeInput.getNonZeroLenString(in, "Enter the last name");
            title = SafeInput.getNonZeroLenString(in, "Enter the title");
            yob = SafeInput.getRangedInt(in, "Enter the year for the age calc: ", 1000, 9999);

            perp = new Person(id, firstName, lastName, title, yob);

            recs.add(perp);

            done = SafeInput.getYNConfirm(in, "Are you done");
        }while(!done);

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file
                = Paths.get(workingDirectory.getPath() + "\\src\\Persondata.txt");

        try
        {

            OutputStream out =
                    new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer =
                    new BufferedWriter(new OutputStreamWriter(out));

            for(Person r : recs)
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