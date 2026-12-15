
import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String usn, name;
    Integer marks;
    Result status;

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        usn = sc.nextLine();

        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        System.out.print("Enter Marks: ");
        marks = sc.nextInt();  // Autoboxing

        if (marks == -1) {
            status = Result.ABSENT;
        }
        else if (marks >= 40) {
            status = Result.PASS;
        }
        else {
            status = Result.FAIL;
        }
    }

    void display() {
        System.out.println("\nSTUDENT DETAILS");
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Result: " + status);
    }
}

public class OnlineExamination {
    public static void main(String[] args) {

        Student s = new Student();

        s.accept();
        s.display();
    }
}
