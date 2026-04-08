package payrollsystem;

class FullTimeEmployee extends Employee implements Taxable, BonusEligible {

    FullTimeEmployee(int id, double salary) {
        super(id, salary);
    }

    public double calculateSalary() {
        return getSalary() + calculateBonus();
    }

    public double calculateTax() {
        return getSalary() * 0.10;
    }

    public double calculateBonus() {
        return getSalary()* 0.20;
    }
}