package motorph;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.Scanner;

public class EmployeeNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your employee number: ");
        String empNumInput = sc.nextLine();

        boolean found = false;

        try {
            InputStream is = EmployeeNumber.class
                    .getClassLoader()
                    .getResourceAsStream("MotorPh_EmployeeData.csv");

            if (is == null) {
                System.out.println("File not found!");
                return;
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            br.readLine(); // skip header

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");

                if (data[0].equals(empNumInput)) {

                    System.out.println("\nEmployee Found:");
                    System.out.println("Employee #: " + data[0]);
                    System.out.println("Last Name: " + data[1]);
                    System.out.println("First Name: " + data[2]);
                    System.out.println("Birthday: " + data[3]);
                    System.out.println("Position: " + data[11]);
                    System.out.println("Basic Salary: " + data[13]);
                    System.out.println("Hourly Rate: " + data[18]);

                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Employee does not exist.");
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        sc.close();
    }
}