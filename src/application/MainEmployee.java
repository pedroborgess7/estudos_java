package application;

import entities.Employee;

import java.sql.SQLOutput;
import java.util.Locale;
import java.util.Scanner;

public class MainEmployee {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Employee e = new Employee();

        System.out.println("Name: ");
        e.name = sc.nextLine();

        System.out.println("Gross Salary: ");
        e.grossSalary=sc.nextDouble();

        System.out.println("Tax: ");
        e.tax=sc.nextDouble();

        System.out.println();

        System.out.println("Employee: "+e);

        System.out.println("Wich percentage to increase salary? ");
        double percentage= sc.nextDouble();
        e.increaseSalary(percentage);


        System.out.println("Update data: " + e);

        sc.close();
    }

}
