package search.file;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileReader {
    public static ArrayList<String> readFile(String dataFile, ArrayList<String> namesData) {
        try {
            File file = new File(dataFile);
            Scanner scannerFile = new Scanner(file);
            while (scannerFile.hasNextLine()) {
                String line = scannerFile.nextLine().trim();
                if (!line.isEmpty()) {
                    namesData.add(line);
                }
            }
            scannerFile.close();
            return namesData;
        } catch (IOException e) {
            System.out.println("Error: Cannot read file " + dataFile);
            return null;
        }
    }
}
