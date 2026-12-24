/**
 Q5. Multiple Interface Implementation.

    Create two interfaces:
    Printable with printDetails()
    Exportable with exportData()
    Create a class StudentReport that implements both interfaces.
    Implement both methods to display student information and export the report in a formatted text representation.
 */
interface Printable {

    void printDetails();
}

interface Exportable {

    void exportData();
}

class StudentReport implements Printable, Exportable {

    int rollNo = 101;
    String name = "Rahul";
    double marks = 85.5;

    public void printDetails() {

        System.out.println("Student Details");
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }

    public void exportData() {

        System.out.println("\nExporting Student Report...");

        System.out.println("Roll No: " + rollNo +
                ", Name: " + name +
                ", Marks: " + marks);
    }

    public static void main(String[] args) {

        StudentReport s = new StudentReport();

        s.printDetails();
        s.exportData();
    }
}