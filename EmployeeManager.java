// File Name: EmployeeManager.java
import java.io.*;
import java.util.*;

public class EmployeeManager {

    public static void main(String[] args) {

        // ================================
        // Task #2 fix: Check argument count
        // ================================
        if (args.length != 1) {
            System.out.println("Error: Wrong number of arguments!");
            System.out.println("Usage: java EmployeeManager <option>");
            System.out.println("Options: l = load | s = show | c = count");
            return; // Early termination if wrong number of arguments
        }

        try {

            // ==================================
            // OPTION: Load employee data and show
            // ==================================
            if (args[0].equals("l")) {
                System.out.println("Loading data ...");

                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")
                        )
                );

                String line = r.readLine();
                String[] employees = line.split(",");

                System.out.println("Data loaded successfully!\n");
                System.out.println("Employee List:");
                for (String emp : employees) {
                    System.out.println(emp.trim());
                }

                r.close();
            }

            // ========================
            // OPTION: Show raw employee data
            // ========================
            else if (args[0].equals("s")) {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")
                        )
                );

                System.out.println("Employee Data:");
                System.out.println(r.readLine());
                r.close();
            }

            // ========================
            // OPTION: Count employees
            // ========================
            else if (args[0].equals("c")) {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")
                        )
                );

                String line = r.readLine();
                String[] employees = line.split(",");

                System.out.println("Total Employees: " + employees.length);

                r.close();
            }

            // ========================
            // INVALID OPTION
            // ========================
            else {
                System.out.println("Error: Invalid option!");
            }

        } catch (Exception e) {
            System.out.println("Error while processing: " + e.getMessage());
        }
    }
}
