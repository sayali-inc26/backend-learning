/* Q4. Employee Salary Calculation Using Inheritance.

    Create a base class Employee containing employee ID, name and basic salary.
    Create three child classes:
    Developer
    Manager
    Tester
    Calculate salary differently for each employee based on their role.
    Display the salary of each employee. */

class EmployeeSal {

    int empId;
    String empName;
    double empSalary;

    EmployeeSal(int empId, String empName, double empSalary) {

        this.empId = empId;
        this.empName = empName;
        this.empSalary = empSalary;
    }

    void display() {

        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Basic Salary: " + empSalary);
    }
}

class Developer extends EmployeeSal {

    Developer(int id, String name, double salary) {
        super(id, name, salary);
    }

    void calculateSalary() {

        double total = empSalary + 10000;

        display();
        System.out.println("Developer Salary: " + total);
    }
}

class Manager extends EmployeeSal {

    Manager(int id, String name, double salary) {
        super(id, name, salary);
    }

    void calculateSalary() {

        double total = empSalary + 20000;

        display();
        System.out.println("Manager Salary: " + total);
    }
}

class Tester extends EmployeeSal {

    Tester(int id, String name, double salary) {
        super(id, name, salary);
    }

    void calculateSalary() {

        double total = empSalary + 5000;

        display();
        System.out.println("Tester Salary: " + total);
    }
}

class Main {

    public static void main(String[] args) {

        Developer d = new Developer(1, "Rahul", 30000);
        Manager m = new Manager(2, "Priya", 40000);
        Tester t = new Tester(3, "Amit", 25000);

        d.calculateSalary();

        System.out.println();

        m.calculateSalary();

        System.out.println();

        t.calculateSalary();
    }
}