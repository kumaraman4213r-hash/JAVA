class Employee {
    protected String name;
    protected double basicSalary;

    Employee(String name, double basicSalary) {
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public double calculateSalary() {
        return basicSalary;
    }

    public void displayDetails() {
        System.out.println("Employee: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}

class Developer extends Employee {
    private double projectAllowance;

    Developer(String name, double basicSalary, double projectAllowance) {
        super(name, basicSalary);
        this.projectAllowance = projectAllowance;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + projectAllowance;
    }
}

class Manager extends Employee {
    private double bonus;

    Manager(String name, double basicSalary, double bonus) {
        super(name, basicSalary);
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + bonus;
    }
}

public class NewExampleInheritance {
    public static void main(String[] args) {
        Employee developer = new Developer("Aman", 35000, 12000);
        Employee manager = new Manager("Priya", 50000, 18000);

        developer.displayDetails();
        System.out.println();
        manager.displayDetails();
    }
}
