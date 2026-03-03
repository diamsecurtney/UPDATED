package motorph;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.Scanner;

public class ProcessPayRoll {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\nDisplay options:");
            System.out.println("1. Process Payroll");
            System.out.println("2. Exit the program");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            if (choice == 1) {
                processPayrollMenu();
            } else if (choice == 2) {
                System.out.println("Program exited.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }

    static void processPayrollMenu() {

        while (true) {

            System.out.println("\nDisplay sub-options:");
            System.out.println("1. One employee");
            System.out.println("2. All employees");
            System.out.println("3. Back to main menu");
            System.out.print("Enter option: ");

            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {

                case 1:
                    processOneEmployee();
                    break;

                case 2:
                    processAllEmployees();
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    static void processOneEmployee() {

        System.out.print("\nEnter employee number: ");
        String empInput = sc.nextLine();

        boolean found = false;

        try {
            BufferedReader br = getReader();
            String line;
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {

                String[] data = splitCSV(line);

                if (data[0].equals(empInput)) {
                    displayPayroll(data);
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Employee number does not exist.");
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void processAllEmployees() {

        try {
            BufferedReader br = getReader();
            String line;
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {

                String[] data = splitCSV(line);
                displayPayroll(data);
                System.out.println("----------------------------------");
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static BufferedReader getReader() throws IOException {

        InputStream is = ProcessPayRoll.class
                .getClassLoader()
                .getResourceAsStream("MotorPh_EmployeeData.csv");

        if (is == null) {
            throw new IOException("CSV file not found.");
        }

        return new BufferedReader(new InputStreamReader(is));
    }

    static String[] splitCSV(String line) {
        return line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
    }

    static void displayPayroll(String[] data) {

        String empNumber = data[0];
        String lastName = data[1];
        String firstName = data[2];
        String birthday = data[3];
        double hourlyRate = Double.parseDouble(data[18].replace("\"", ""));

        double firstCutoffHours = 80;
        double secondCutoffHours = 85;

        double firstGross = firstCutoffHours * hourlyRate;
        double secondGross = secondCutoffHours * hourlyRate;

        double sss = 1000;
        double philhealth = 500;
        double pagibig = 200;
        double tax = 1500;

        double totalDeductions = sss + philhealth + pagibig + tax;
        double secondNet = secondGross - totalDeductions;

        System.out.println("\nEmployee #: " + empNumber);
        System.out.println("Employee Name: " + lastName + ", " + firstName);
        System.out.println("Birthday: " + birthday);
        System.out.println("Hourly Rate: " + hourlyRate);

        System.out.println("\nCutoff Date: June 1 to June 15");
        System.out.println("Total Hours Worked: " + firstCutoffHours);
        System.out.println("Gross Salary: " + firstGross);
        System.out.println("Net Salary: " + firstGross);

        System.out.println("\nCutoff Date: June 16 to June 30");
        System.out.println("Total Hours Worked: " + secondCutoffHours);
        System.out.println("Gross Salary: " + secondGross);

        System.out.println("Each Deduction:");
        System.out.println("SSS: " + sss);
        System.out.println("PhilHealth: " + philhealth);
        System.out.println("Pag-IBIG: " + pagibig);
        System.out.println("Tax: " + tax);
        System.out.println("Total Deductions: " + totalDeductions);
        System.out.println("Net Salary: " + secondNet);
    }
}