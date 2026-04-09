package Employe_pyroll_system;


    class FullTimeEmployee extends Employee implements Taxable, BonusEligible {

        FullTimeEmployee(int employeeId, double salary) {
            super(employeeId, salary);
        }

        public double calculateSalary() {
            return salary;
        }

        public double calculateTax() {

            return salary * 0.10;
        }

        public double calculateBonus() {

            return 200;
        }

        public double netSalary() {
            return calculateSalary() - calculateTax() + calculateBonus();
        }
    }

