package Employe_pyroll_system;

class PartTimeEmployee extends Employee implements Taxable {
    int hours;
    double rate;

    PartTimeEmployee(int employeeId, int hours, double rate) {
        super(employeeId, 0);
        this.hours = hours;
        this.rate = rate;
    }

    public double calculateSalary() {
        return hours * rate;
    }

    public double calculateTax() {
        return calculateSalary() * 0.10;
    }

    public double netSalary() {
        return calculateSalary() - calculateTax();
    }
}
