import java.util.Scanner;

class StringDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter email address:");
        String email = sc.nextLine();

        int p = email.indexOf("@");

        System.out.println("Length: " + email.length());
        System.out.println("Username: " + email.substring(0, p));

        String domain = email.substring(p + 1);
        System.out.println("Domain: " + domain);

        if (domain.equals("bmsce.ac.in"))
            System.out.println("Email belongs to BMSCE");
        else
            System.out.println("Email does not belong to BMSCE");

        System.out.println("Lowercase: " + email.toLowerCase());

        System.out.println("Enter prefix:");
        String pre = sc.nextLine();

        if (email.startsWith(pre))
            System.out.println("Email starts with prefix");
        else
            System.out.println("Email does not start with prefix");

        if (email.endsWith("bmsce.ac.in"))
            System.out.println("Valid domain");
        else
            System.out.println("Invalid domain");

        System.out.println("Updated email: " +
            email.replace("bmsce.ac.in", "cse.bmsce.ac.in"));

        System.out.println("Enter a character or sequence:");
        String ch = sc.nextLine();

        if (email.contains(ch))
            System.out.println("Email contains: " + ch);
        else
            System.out.println("Email does not contain: " + ch);

        System.out.println("Trimmed email: " + email.trim());

        System.out.println("Enter second email:");
        String email2 = sc.nextLine();

        if (email.equalsIgnoreCase(email2))
            System.out.println("Both emails are identical");
        else
            System.out.println("Both emails are not identical");

        sc.close();
    }
}