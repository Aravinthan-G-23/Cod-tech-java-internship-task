import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class Main {
    private static final String DATA_FILE = "employee_data.txt";
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("FILE OPERATIONS DEMO");
        System.out.println("======================");
        showMenu();

        int choice;
        do {
            System.out.print("\nSelect operation (1-5): ");
            choice = getIntInput();

            switch (choice) {
                case 1 -> writeToFile();
                case 2 -> readFile();
                case 3 -> appendToFile();
                case 4 -> modifyFile();
                case 5 -> System.out.println(" Thank you for using File Operations Demo!");
                default -> System.out.println("Invalid option!");
            }
        } while (choice != 5);
        scanner.close();
    }

    private static void writeToFile() {
        try {
            Path path = Paths.get(DATA_FILE);
            List<String> employeeData = Arrays.asList(
                    "EMPLOYEE DATABASE",
                    "=================",
                    "ID,Name,Department,Salary",
                    "101,Ram Kumar,IT,50000",
                    "102,Sita Devi,HR,45000",
                    "103,Ajay Singh,Finance,55000",
                    "================="
            );

            Files.write(path, employeeData, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);

            System.out.println("File '" + DATA_FILE + "' created & written successfully!");
            System.out.println("Added " + employeeData.size() + " lines of data.");

        } catch (IOException e) {
            System.err.println("Write error: " + e.getMessage());
        }
    }

    private static void readFile() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            System.out.println("File not found! Create it first (Option 1)");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            System.out.println("\n FILE CONTENT:");
            System.out.println("─".repeat(50));
            String line;
            int lineNum = 1;
            while ((line = reader.readLine()) != null) {
                System.out.printf("%3d: %s%n", lineNum++, line);
            }
            System.out.println("─".repeat(50));

        } catch (IOException e) {
            System.err.println(" Read error: " + e.getMessage());
        }
    }
    private static void appendToFile() {
        try {
            Path path = Paths.get(DATA_FILE);
            if (!Files.exists(path)) {
                System.out.println("File not found! Create first (Option 1)");
                return;
            }

            System.out.print("Enter new employee data (ID,Name,Dept,Salary): ");
            String newData = scanner.nextLine();

            // FIXED: Correct order - bytes, charset, then OpenOptions
            Files.write(path, (newData + "\n").getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.APPEND);

            System.out.println("Data appended successfully!");

        } catch (IOException e) {
            System.err.println("Append error: " + e.getMessage());
        }
    }
    private static void modifyFile() {
        Path path = Paths.get(DATA_FILE);
        if (!Files.exists(path)) {
            System.out.println(" File not found! Create first (Option 1)");
            return;
        }

        try {
            // Read entire content
            String content = Files.readString(path, StandardCharsets.UTF_8);

            System.out.print("Enter text to search: ");
            String searchText = scanner.nextLine();
            System.out.print("Enter replacement text: ");
            String replaceText = scanner.nextLine();

            // Modify content
            String updatedContent = content.replaceAll(searchText, replaceText);

            // Write back
            Files.writeString(path, updatedContent, StandardCharsets.UTF_8);

            System.out.println("File modified!");
            System.out.printf("'%s' → '%s'%n", searchText, replaceText);

        } catch (IOException e) {
            System.err.println(" Modify error: " + e.getMessage());
        }
    }
    private static int getIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void showMenu() {
        System.out.println("\n MENU OPTIONS:");
        System.out.println("1. Write/Create File");
        System.out.println("2. Read File");
        System.out.println("3. Append Data");
        System.out.println("4. Modify File");
        System.out.println("5. Exit");
    }
}