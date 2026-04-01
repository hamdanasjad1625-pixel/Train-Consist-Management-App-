import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Class representing a passenger bogie
class Bogie {
    private String name;
    private int capacity;

    public Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        return name + " (" + capacity + " seats)";
    }
}

public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Create a list of passenger bogies
        List<Bogie> passengerBogies = new ArrayList<>();

        // Add bogies with capacities
        passengerBogies.add(new Bogie("Sleeper", 72));
        passengerBogies.add(new Bogie("AC Chair", 56));
        passengerBogies.add(new Bogie("First Class", 50));

        System.out.println("\nPassenger bogies before sorting:");
        for (Bogie bogie : passengerBogies) {
            System.out.println(bogie);
        }

        // Sort bogies by capacity using Comparator
        passengerBogies.sort(Comparator.comparingInt(Bogie::getCapacity));

        System.out.println("\nPassenger bogies after sorting by capacity (ascending):");
        for (Bogie bogie : passengerBogies) {
            System.out.println(bogie);
        }
    }
}