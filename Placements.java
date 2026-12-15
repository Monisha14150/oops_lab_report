import java.util.*;

class Student {
    String USN, Name, Branch;
    double CGPA;

    Student(String u, String n, String b, double c) {
        USN = u;
        Name = n;
        Branch = b;
        CGPA = c;
    }

    void display() {
        System.out.println(USN + " " + Name + " " + Branch + " " + CGPA);
    }
}

public class Placements {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter USN: ");
            String u = sc.next();

            System.out.print("Enter Name: ");
            String name = sc.next();

            System.out.print("Enter Branch: ");
            String b = sc.next();

            System.out.print("Enter CGPA: ");
            double c = sc.nextDouble();

            Student s = new Student(u, name, b, c);

            list.add(s);
            map.put(u, s);
        }

        System.out.print("Enter USN to search: ");
        String key = sc.next();

        if (map.containsKey(key)) {
            System.out.println("Student Found:");
            map.get(key).display();
        }
        else {
            System.out.println("Student Not Found");
        }

        System.out.print("Enter USN to remove: ");
        String remove = sc.next();

        if (map.containsKey(remove)) {
            Student s = map.remove(remove);
            list.remove(s);
            System.out.println("Student Removed");
        }
        else {
            System.out.println("Student Not Found");
        }

        System.out.println("All Registered Students:");

        Iterator<Student> it = list.iterator();

        while (it.hasNext()) {
            it.next().display();
        }
    }
}