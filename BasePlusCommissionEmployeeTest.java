import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;
// SalesEmployees
//This program consists of three classes CommissionEmployee, BasePlusCommissionEmployee,
// and BasePlusCommissionEmployeeTest
//You can use the commemp.txt and baseplusemp.txt files
// found in the Lesson 3 Homework file on Canvas as your input files

public class BasePlusCommissionEmployeeTest { //This class includes the main method.
    public static void main(String[] args) throws IOException {
        // Note: as a part of Scanner creation must check for existence of the input file

        // Create two ArrayList objects, one for the CommissionEmployees called commOnlyEmp,
        // and one for the BasePlusCommissionEmployees called basePlusCommEmp.
        ArrayList<CommissionEmployee> commOnlyEmp = new ArrayList<>();
        ArrayList<BasePlusCommissionEmployee> basePlusCommEmp = new ArrayList<>();

        //Request and read in the name of the file with CommissionEmployee data.
        //(This file includes on each line values for the 4 constructor parameters in order.)
        //(use my commemp.txt as the input file
        //Create a Scanner for this file
        //For each line
        //Read in the four values
        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter the name of the input file with Commission Only Salespersons Data: ");
        String fileInput = scan.nextLine();
        //Create a CommissionEmployee based on those variables and add to the commOnlyEmp ArrayList
        File commOnlyEmpFile = new File(fileInput);
        if (!commOnlyEmpFile.exists()) {
            System.out.println("File does not exist");
            return;
        }
        Scanner fileScan = new Scanner(commOnlyEmpFile);
        while (fileScan.hasNextLine()) {
            String line = fileScan.nextLine();
            String[] parts = line.split("\\s+");
            CommissionEmployee employee = new CommissionEmployee(
                    parts[0],
                    parts[1],
                    Double.parseDouble(parts[2]),
                    Double.parseDouble(parts[3])
            );
            commOnlyEmp.add(employee);
        }
        fileScan.close();
        //Request and read in the name of the file with BasePlusCommissionEmployee data.
        //(This file includes on each line the values for the 5 constructor parameters
        //in the same order as in the constructor.) (use my baseplusemp.txt as the input file)
        //Create a Scanner for this file
        //For each line
        //Read in the five values
        System.out.println("Please enter the name of the input file with Base Plus Commission Salespersons: ");
        String fileInput1 = scan.nextLine();
        //Create a BasePlusCommissionEmployee based on those variables and add to the basePlusCommEmp ArrayList
        File basePlusCommEmpFile = new File(fileInput1);
        if (!basePlusCommEmpFile.exists()) {
            System.out.println("File does not exist");
            return;
        }
        Scanner fileScan1 = new Scanner(basePlusCommEmpFile);
        while (fileScan1.hasNextLine()) {
            String line1 = fileScan1.nextLine();
            String[] parts = line1.split("\\s+");
            BasePlusCommissionEmployee employee = new BasePlusCommissionEmployee(
                    parts[0],
                    parts[1],
                    Double.parseDouble(parts[4]),
                    Double.parseDouble(parts[2]),
                    Double.parseDouble(parts[3])
            );
            basePlusCommEmp.add(employee);
        }
        fileScan1.close();

        //Request the name of an output file
        //Create a PrintWriter for that output file
        //Create an output file formatted  equivalent to that found
        // in salarystats.txt found in the Lesson 3 Homework file on Canvas and shown below.
        double commTotal = 0.0;
        double basePlusTotal = 0.0;
        System.out.println("Please enter the name of the output file: ");
        String outputFile = scan.nextLine();
        try (PrintWriter writer = new PrintWriter(outputFile)) {
            writer.println("Statistics On Commission Only Employees");
            writer.printf("%-12s %-12s %-20s%n", "FNAME", "LNAME", "Total Compensation");

            for (CommissionEmployee emp : commOnlyEmp) {
                writer.println(emp);   // calls toString()
                commTotal += emp.earnings();
            }

            writer.printf("Total Compensation For Commission Only Employees Is: $%,.2f%n%n", commTotal);

            writer.println("Statistics On Base Pay Plus Commission Employees");
            writer.printf("%-12s %-12s %-20s%n", "FNAME", "LNAME", "Total Compensation");

            for (BasePlusCommissionEmployee emp : basePlusCommEmp) {
                writer.println(emp);   // calls toString()
                basePlusTotal += emp.earnings();
            }
            writer.println();
            writer.printf("Total Compensation For Base Pay Plus Commission Employees Is: $%,.2f%n", basePlusTotal);
            writer.printf("Total Compensation For All Employees Is: $%,.2f%n", commTotal + basePlusTotal);
        } catch (IOException e) {
            System.out.println("An error occurred while appending"
                    + " to the file: " + e.getMessage());
        }

        //Use an enhanced loop through each ArrayList
        //Don’t forget to close the output file.
        scan.close();
    }
}

class CommissionEmployee {
    private final String firstName;
    private final String lastName;
    private double grossSales;
    private double commissionPercent; // As a percentage

    CommissionEmployee(String firstName, String lastName, double grossSales, double commissionPercent) { //Has a constructor which accepts values for the 4 instance variables in the order shown above.
        //Sets the first and last names within the constructor
        this.firstName = firstName;
        this.lastName = lastName;
        //Calls mutators for grossSales and commissionPercent.
        setGrossSales(grossSales);
        setCommissionPercent(commissionPercent);
    }

    public void setGrossSales(double grossSales) {
        //The setGrossSales mutator will throw an IllegalArgumentException
        // ("Gross sales must be >= 0.0") if the grossSales are less than 0.0
        if (grossSales < 0.0) {
            throw new IllegalArgumentException("Gross sales must be >= 0.0");
        }

        this.grossSales = grossSales;
    }

    public void setCommissionPercent(double commissionPercent) {
        //The setCommissionPercent mutator will throw IllegalArgumentException
        //( "Commission rate must be >= 0.0 and <= 100.0") if the commission rate
        //as a percentage is less than 0.0 or greater than 100.0
        if (commissionPercent < 0.0 || commissionPercent > 100.0) {
            throw new IllegalArgumentException("Commission rate must be >= 0.0 and <= 100.0");
        }

        this.commissionPercent = commissionPercent;
    }

    //Has accessor methods for all four instance variables
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public double getGrossSales() {
        return grossSales;
    }

    public double getCommissionPercent() {
        return commissionPercent;
    }

    public double earnings() {
        //Has an earnings() method that calculates the earnings as the product of
        //grossSales and the rate (commissionPercent/100.0).
        double earnings;
        earnings = (grossSales * commissionPercent) / 100;
        return earnings;
    }

    public String toString() {
        //A toString() method which returns a String with a description of the
        //CommissionEmployee based on the instance variables.
        return String.format("%-12s %-12s $%,.2f",
                firstName, lastName, earnings());
    }

}

class BasePlusCommissionEmployee extends CommissionEmployee {
    //This class extends CommissionEmployee
    private double baseSalary;

    BasePlusCommissionEmployee(String firstName, String lastName, double baseSalary,
                               double grossSales, double commissionPercent) {
        //Has a constructor which accepts the values for the 4 instance variables of
        //CommissionEmployee and an additional parameter with a value for baseSalary.
        //The constructor calls super with appropriate values and then calls setBaseSalary.
        super(firstName, lastName, grossSales, commissionPercent);
        setBaseSalary(baseSalary);
    }

    public void setBaseSalary(double baseSalary) {
        //The setBaseSalary mutator will throw new IllegalArgumentException
        //("Base salary must be >= 0.0") if the baseSalary is negative.
        if (baseSalary < 0.0) {
            throw new IllegalArgumentException("Base salary must be >= 0.0");
        }

        this.baseSalary = baseSalary;
    }

    @Override public double earnings() {
        //Has an earnings() method that overrides earning and calculates
        //the earnings with as the sum of the baseSalary and super.earnings()
        double earnings;
        earnings = (baseSalary + super.earnings());
        return earnings;
    }

    @Override public String toString() {
        //An overridden to String() method that returns a String that includes the baseEarnings.
        return String.format("%-12s %-12s $%,.2f",
                getFirstName(), getLastName(), earnings());
    }

}
/* Sample Input From Screen

Please enter the name of the input file with Commission Only Salespersons Data:
commemp.txt
Please enter the name of the input file with Base Plus Commission Salespersons:
baseplusemp.txt
Please enter the name of the output file: salarystats.txt

Sample Output:

Statistics On Commission Only Employees
FNAME     LNAME     Total Compensation
Jose            Ramos         $605.00
James         Rossner       $961.00
Olivia         Lannier       $859.50
Alicia         Keys           $1029.46
James         Toros          $2295.75
Dotty          Dickson      $1566.03
Total Compensation For Commission Only Employees Is: $7316.74

Statistics On Base Pay Plus Commission Employees
FNAME     LNAME     Total Compensation
Henry         Hali            $3738.02
Hallie         Hendrix      $4181.32
Coco           Sanchez      $4873.81
Ilya             Kurayakin  $3115.23
Mary           Lamb         $1605.75
Total Compensation For Commission Only Employees Is: $17514.12

Total Compensation For All Employees Is: $24830.86

*/