interface ParkingCharge {
    double calculateCharge();
    void displayDetails();
}

abstract class VehicleParking implements ParkingCharge {
    String number, type;
    int hours;

    VehicleParking(String number, String type, int hours) {
        this.number = number;
        this.type = type;
        this.hours = hours;
    }

    public void displayDetails() {
        System.out.println("Vehicle Number: " + number);
        System.out.println("Vehicle Type: " + type);
        System.out.println("Parking Hours: " + hours);
        System.out.println("Parking Charge: Rs." + calculateCharge());
    }
}

class TwoWheeler extends VehicleParking {
    TwoWheeler(String number, int hours) {
        super(number, "Two Wheeler", hours);
    }

    public double calculateCharge() {
        if (hours <= 2)
            return hours * 20;
        else
            return (2 * 20) + (hours - 2) * 10;
    }
}

class FourWheeler extends VehicleParking {
    FourWheeler(String number, int hours) {
        super(number, "Four Wheeler", hours);
    }

    public double calculateCharge() {
        if (hours <= 2)
            return hours * 50;
        else
            return (2 * 50) + (hours - 2) * 30;
    }
}

public class ParkingMain {
    public static void main(String[] args) {
        TwoWheeler t = new TwoWheeler("KA34GH67", 6);

        System.out.println("Two Wheeler Details");
        t.displayDetails();

        FourWheeler f = new FourWheeler("KA78GH94", 4);

        System.out.println("Four Wheeler Details");
        f.displayDetails();
    }
}