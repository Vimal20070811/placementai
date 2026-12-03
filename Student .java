class Student {

    int rollNo;
    String name;
    String course;
    double fees;
    String email;

    Student(int rollNo, String name) {
        this(rollNo, name, "General", 50000.0);
    }

    Student(int rollNo, String name, String course) {
        this(rollNo, name, course, 50000.0);
    }

    Student(int rollNo, String name,
            String course, double fees) {

        this(rollNo, name, course, fees,
             rollNo + "@college.com");
    }

    Student(int rollNo, String name,
            String course, double fees, String email) {

        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = email;
    }

    // Copy constructor
    Student(Student s) {
        this(s.rollNo, s.name, s.course, s.fees, s.email);
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Fees: " + fees);
        System.out.println("Email: " + email);
        System.out.println("----------------");
    }
}

public class StudentTest {

    public static void main(String[] args) {

        Student s1 = new Student(1, "Arun");

        Student s2 = new Student(2, "Bala", "IT");

        Student s3 = new Student(3, "Charan", "CSE", 60000);

        Student s4 = new Student(4, "Divya", "ECE",
                                 55000, "divya@gmail.com");

        Student s5 = new Student(s4);

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();

        s4.name = "Changed Name";

        System.out.println("Original:");
        s4.display();

        System.out.println("Copied:");
        s5.display();
    }
}