
/**
 * Q2. Employee Object Counter.
 * Create an Employee class with employee ID, name and salary. Use a static
 * variable to maintain the total number of Employee objects created.
 * Write a program to create five employees and display their individual details
 * along with the total employee count.
 */
class Employee {

    int empId;
    String name;
    double salary;

    static int count = 0;

    Employee(int empId, String name, double salary) {

        this.empId = empId;
        this.name = name;
        this.salary = salary;

        count++;
    }

    void display() {

        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println();
    }

    public static void main(String[] args) {

        Employee e1 = new Employee(1, "Rahul", 25000);
        Employee e2 = new Employee(2, "Priya", 30000);
        Employee e3 = new Employee(3, "Amit", 35000);
        Employee e4 = new Employee(4, "Sneha", 40000);
        Employee e5 = new Employee(5, "Rohan", 45000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        System.out.println("Total Employees: " + count);
    }
}