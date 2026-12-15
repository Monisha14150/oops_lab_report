
class BusReservation {
    boolean seat = true;

    // Without synchronization
    void book() {
        if (seat) {
            System.out.println(
                Thread.currentThread().getName()
                + " is booking the seat");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            System.out.println("Seat booked successfully");
            seat = false;
        } else {
            System.out.println("Seat not available");
        }
    }

    // With synchronization
    synchronized void bookSync() {
        if (seat) {
            System.out.println(
                Thread.currentThread().getName()
                + " is booking the seat");

            System.out.println("Seat booked successfully");
            seat = false;
        } else {
            System.out.println("Seat not available");
        }
    }
}

public class BusBook {
    public static void main(String[] args) throws InterruptedException {

        BusReservation b = new BusReservation();

        System.out.println("Without Synchronization");

        Thread t1 = new Thread(() -> b.book(), "Thread 1");
        Thread t2 = new Thread(() -> b.book(), "Thread 2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        b.seat = true;

        System.out.println("\nWith Synchronization");

        Thread t3 = new Thread(() -> b.bookSync(), "Thread 3");
        Thread t4 = new Thread(() -> b.bookSync(), "Thread 4");

        t3.start();
        t4.start();
    }
}
