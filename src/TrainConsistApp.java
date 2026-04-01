import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// Bogie class (same as UC7)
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
        passengerBogies.add(new Bogie("Sleeper", 72));
        passengerBogies.add(new Bogie("AC Chair", 56));
        passengerBogies.add(new Bogie("First Class", 50));
        passengerBogies.add(new Bogie("Executive", 80));

        System.out.println("\nAll passenger bogies:");
        passengerBogies.forEach(System.out::println);

        // UC8: Filter bogies with capacity > 60 using Stream API
        List<Bogie> highCapacityBogies = passengerBogies.stream()
                .filter(b -> b.getCapacity() > 60)  // filter condition
                .collect(Collectors.toList());      // collect results into a new list

        System.out.println("\nPassenger bogies with capacity > 60:");
        highCapacityBogies.forEach(System.out::println);

        // Original list remains unchanged
        System.out.println("\nOriginal bogie list remains unchanged:");
        passengerBogies.forEach(System.out::println);
    }
}