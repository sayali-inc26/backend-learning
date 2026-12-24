import java.util.Scanner;

/**
 Q4. Employee Salary Calculation Using Inheritance.

Create a base class Employee containing employee ID, name and basic salary.
Create three child classes:
Developer
Manager
Tester
Calculate salary differently for each employee based on their role.

Display the salary of each employee.
 
 */

class Employee {

    String empId;
    String empName;
    double empSalary;

    Employee( String empId,String empName,double empSalary){
        this.empId = empId;
        this.empName = empName;
        this.empSalary = empSalary;

    }

    void displayEmpSalary(){
        System.out.println("Employee id: "+empId);
        System.out.println("Employee name: " +empName);
        System.out.println("Employee salary is: "+empSalary);
    }
}


class question4 extends Employee {

    question4(String empId, String empName, double empSalary) {
        super(empId, empName, empSalary);

    }

     void calculateSalary() {
        empSalary = empSalary + (empSalary * 2);
        System.out.println("Developer salary is: "+empSalary);
    }



}
class Manager extends Employee{

    Manager(String empId, String empName, double empSalary) {
        super(empId, empName, empSalary);


    }

     void calculateSalary() {
        empSalary = empSalary + (empSalary * 3);
        System.out.println("Manager salary is: "+empSalary);
    }
    
}

class  Tester extends Employee{

    Tester(String empId, String empName, double empSalary) {
        super(empId, empName, empSalary);
    }

     void calculateSalary() {
        empSalary = empSalary + (empSalary * 1.5);
        System.out.println("Tester salary is: "+empSalary);
    }
    
}

class  Main{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter employee id: ");
        String id = sc.next();

        System.out.println("Enter employee name: ");
        String name = sc.next();

        System.out.println("Enter employee salary: ");
        double salary = sc.nextDouble();

        
        question4 dev = new  question4(id, name, salary);
        dev.calculateSalary();

        Manager man = new Manager(id, name, salary);
        man.calculateSalary();

        Tester tes = new Tester(id, name, salary);
        tes.calculateSalary();


    }
}