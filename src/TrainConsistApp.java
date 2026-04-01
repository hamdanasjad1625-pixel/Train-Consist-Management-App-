import java.util.LinkedList;

public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Create LinkedList to maintain the order of bogies
        LinkedList<String> trainConsist = new LinkedList<>();

        // Add bogies in order: Engine → Passenger → Cargo → Guard
        trainConsist.add("Engine");   // 0
        trainConsist.add("Sleeper");  // 1
        trainConsist.add("AC");       // 2
        trainConsist.add("Cargo");    // 3
        trainConsist.add("Guard");    // 4

        System.out.println("\nInitial train consist:");
        System.out.println(trainConsist);

        // Insert Pantry Car at position 2 (between Sleeper and AC)
        trainConsist.add(2, "Pantry Car");

        System.out.println("\nAfter inserting Pantry Car at position 2:");
        System.out.println(trainConsist);

        // Remove first bogie (Engine)
        trainConsist.removeFirst();

        // Remove last bogie (Guard)
        trainConsist.removeLast();

        System.out.println("\nAfter removing first and last bogies:");
        System.out.println(trainConsist);
    }
}