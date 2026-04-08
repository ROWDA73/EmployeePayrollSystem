package payrollsystem;

abstract class Employee {
    int employeeId;
    double salary;

    Employee(int id, double salary) {
        this.employeeId = id;
        this.salary = salary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    abstract double calculateSalary();
}