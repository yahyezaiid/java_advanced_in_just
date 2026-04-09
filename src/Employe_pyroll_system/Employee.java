package Employe_pyroll_system;

abstract class Employee {
    public int employeeId;
    public double salary;

    Employee(int employeeId, double salary) {
        this.employeeId = employeeId;
        this.salary = salary;
    }

//    abstract method
    abstract double calculateSalary();
}
