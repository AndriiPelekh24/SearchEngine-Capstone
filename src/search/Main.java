package search;

import search.file.FileReader;
import search.search.Search;

import java.util.*;



public class Main {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        String dataFile = null;

        for (int i = 0; i < args.length - 1; i += 2) {
            switch (args[i]) {
                case "--data":
                    dataFile = args[i + 1];
                    break;
            }
        }

        if (dataFile != null) {
            names = FileReader.readFile(dataFile, names);
            if (names == null) {
                return;
            }
            Search.buildInvertedIndex(names);
        }

        while (true) {
            printMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 0) {
                System.out.println("Bye!");
                break;
            }

            menuOperations(choice, names);
        }
    }


    public static void printMenu() {
        System.out.println("\n=== Menu ===");
        System.out.println("1. Find a person");
        System.out.println("2. Print all people");
        System.out.println("0. Exit");
    }

    public static void menuOperations(int choice, ArrayList<String> list) {
        switch (choice) {
            case 1:
                Search.searchEngine(list);
                break;
            case 2:
                printAllPeople(list);
                break;
            default:
                System.out.println("Incorrect option! Try again.");
                break;
        }
    }

    public static void printAllPeople(ArrayList<String> list) {
        System.out.println("\n=== List of people ===");
        if (list.isEmpty()) {
            System.out.println("No people found.");
        } else {
            list.forEach(System.out::println);
        }
    }


}