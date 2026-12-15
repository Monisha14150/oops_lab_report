import java.util.*;

public class BusRoute {
    public static void main(String[] args) {
        LinkedList<String> bus = new LinkedList<>();

        bus.add("Bangalore");
        bus.add("Mysore");
        bus.add("Mandya");

        bus.addFirst("Tumkur");
        System.out.println("Added at beginning");

        bus.addLast("Hassan");
        System.out.println("Added at end");

        bus.add(2, "Channapatna");
        System.out.println("Added at position 2");

        bus.remove("Mysore");
        System.out.println("Stop deleted");

        bus.remove(0);
        System.out.println("First stop deleted");

        if (bus.contains("Mandya"))
            System.out.println("Stop found");
        else
            System.out.println("Stop not found");

        System.out.println("Bus Route: " + bus);
    }
}