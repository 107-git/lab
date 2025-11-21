// File Name: EmployeeManager.java
import java.io.*;
import java.util.*;

public class EmployeeManager {

    public static void main(String[] args) {

        // -------------------------------
        // Check if argument is provided
        // -------------------------------
        if (args.length != 1) {
            System.out.println("Error: Please provide exactly one argument.");
            System.out.println("Usage:");
            System.out.println("  l      -> List all employees");
            System.out.println("  s      -> Show random employee");
            System.out.println("  +name  -> Add employee");
            System.out.println("  ?name  -> Search employee");
            System.out.println("  c      -> Count employees");
            System.out.println("  uname  -> Update employee");
            System.out.println("  dname  -> Delete employee");
            return;
        }

        String arg = args[0];

        // --------------------------------
        // List employee data
        // --------------------------------
        if (arg.equals("l")) {
            System.out.println("Loading data...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));
                String line = r.readLine();
                String employees[] = line.split(",");
                for (String emp : employees) {
                    System.out.println(emp);
                }
                r.close();
            } catch (Exception e) {
                System.out.println("Error reading file.");
            }
            System.out.println("Data Loaded.");
        }

        // --------------------------------
        // Show random employee
        // --------------------------------
        else if (arg.equals("s")) {
            System.out.println("Loading data...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));
                String line = r.readLine();
                String employees[] = line.split(",");
                Random rand = new Random();
                int index = rand.nextInt(employees.length);
                System.out.println(employees[index]);
                r.close();
            } catch (Exception e) {
                System.out.println("Error reading file.");
            }
            System.out.println("Data Loaded.");
        }

        // --------------------------------
        // Add new employee
        // Example: +Kabita
        // --------------------------------
        else if (arg.startsWith("+")) {
            System.out.println("Loading data...");
            try {
                String newName = arg.substring(1);
                BufferedWriter w = new BufferedWriter(
                        new FileWriter("employees.txt", true));
                w.write(", " + newName);
                w.close();
            } catch (Exception e) {
                System.out.println("Error writing file.");
            }
            System.out.println("Data Loaded.");
        }

        // --------------------------------
        // Search employee
        // Example: ?Kabita
        // --------------------------------
        else if (arg.startsWith("?")) {
            System.out.println("Loading data...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));
                String line = r.readLine();
                String employees[] = line.split(",");
                String searchName = arg.substring(1);
                boolean found = false;

                for (String emp : employees) {
                    if (emp.equals(searchName)) {
                        System.out.println("Employee found!");
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("Employee not found.");
                }
                r.close();
            } catch (Exception e) {
                System.out.println("Error reading file.");
            }
            System.out.println("Data Loaded.");
        }

        // --------------------------------
        // Count employees (word count)
        // --------------------------------
        else if (arg.equals("c")) {
            System.out.println("Loading data...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));
                String line = r.readLine();
                String employees[] = line.split(",");
                System.out.println(employees.length + " employee(s) found");
                r.close();
            } catch (Exception e) {
                System.out.println("Error reading file.");
            }
            System.out.println("Data Loaded.");
        }

        // --------------------------------
        // Update employee
        // Example: uKabita
        // Replaces Kabita with "Updated"
        // --------------------------------
        else if (arg.startsWith("u")) {
            System.out.println("Loading data...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));
                String line = r.readLine();
                String employees[] = line.split(",");
                String name = arg.substring(1);

                for (int i = 0; i < employees.length; i++) {
                    if (employees[i].equals(name)) {
                        employees[i] = "Updated";
                    }
                }

                BufferedWriter w = new BufferedWriter(
                        new FileWriter("employees.txt"));
                w.write(String.join(",", employees));
                w.close();
                r.close();
            } catch (Exception e) {
                System.out.println("Error updating file.");
            }
            System.out.println("Data Updated.");
        }

        // --------------------------------
        // Delete employee
        // Example: dKabita
        // --------------------------------
        else if (arg.startsWith("d")) {
            System.out.println("Loading data...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));
                String line = r.readLine();
                String employees[] = line.split(",");

                String removeName = arg.substring(1);
                List<String> list = new ArrayList<>(Arrays.asList(employees));
                list.remove(removeName);

                BufferedWriter w = new BufferedWriter(
                        new FileWriter("employees.txt"));
                w.write(String.join(",", list));
                w.close();
                r.close();

            } catch (Exception e) {
                System.out.println("Error deleting data.");
            }
            System.out.println("Data Deleted.");
        }

        // --------------------------------
        // Invalid argument
        // --------------------------------
        else {
            System.out.println("Invalid argument. Please try again.");
        }
    }
}
