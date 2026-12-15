import java.util.*;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String msg) {
        super(msg);
    }
}

class Reservation {
    boolean seats[] = new boolean[10];

    void reserve(int n) throws SeatAlreadyBookedException {
        if (n < 1 || n > 10)
            throw new IllegalArgumentException("Invalid seat number");

        if (seats[n - 1])
            throw new SeatAlreadyBookedException("Seat already booked");

        seats[n - 1] = true;
        System.out.println("Seat reserved successfully");
    }
}

class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        try {
            System.out.print("Enter seat number (1-10): ");
            int n = sc.nextInt();
            r.reserve(n);
        }
        catch (SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        catch (InputMismatchException e) {
            System.out.println("Incorrect input");
        }
        finally {
            System.out.println("Transaction completed");
        }
    }
}