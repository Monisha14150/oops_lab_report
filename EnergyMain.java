abstract class EnergySource {
    int id;
    String name;
    double energy;

    EnergySource(int i, String n, double e) {
        id = i;
        name = n;
        energy = e;
    }

    abstract double calculateEfficiency();

    void display() {
        System.out.println("ID: " + id);
        System.out.println("NAME: " + name);
        System.out.println("ENERGY: " + energy + " KWH");
        System.out.println("EFFICIENCY: " + calculateEfficiency() + "%");
    }
}

class SolarEnergy extends EnergySource {
    SolarEnergy(int i, String n, double e) {
        super(i, n, e);
    }

    double calculateEfficiency() {
        return (energy / 5000) * 100;
    }
}

class WindEnergy extends EnergySource {
    WindEnergy(int i, String n, double e) {
        super(i, n, e);
    }

    double calculateEfficiency() {
        return (energy / 8000) * 100;
    }
}

public class EnergyMain {
    public static void main(String[] args) {
        EnergySource e;

        e = new SolarEnergy(100, "Solar Power", 4000);
        e.display();

        System.out.println();

        e = new WindEnergy(101, "Wind Power", 9000);
        e.display();
    }
}