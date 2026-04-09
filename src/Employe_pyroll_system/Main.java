package Employe_pyroll_system;

import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {

        FullTimeEmployee f = new FullTimeEmployee(1, 1000);

        System.out.println("______________Employee pyroll system _____________________");
        System.out.println("FullTime Employee:");
        System.out.println("Salary: " + f.calculateSalary());
        System.out.println("Tax: " + f.calculateTax());
        System.out.println("Bonus: " + f.calculateBonus());
        System.out.println("Net Salary: " + f.netSalary());

        System.out.println("----------------------");

        PartTimeEmployee p = new PartTimeEmployee(2, 20, 10);

        System.out.println("PartTime Employee:");
        System.out.println("Salary: " + p.calculateSalary());
        System.out.println("Tax: " + p.calculateTax());
        System.out.println("Net Salary: " + p.netSalary());
    }
}
