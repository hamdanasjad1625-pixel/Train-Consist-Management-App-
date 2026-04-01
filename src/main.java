import java.util.ArrayList;
import java.util.List;

public class TrainConsistApp {

    public static void main(String[] args) {

        // Welcome message
        System.out.println("=== Train Consist Management App ===");

        // UC1: Initialize empty consist
        List<String> bogies = new ArrayList<>();
        System.out.println("Train consist initialized.");
        System.out.println("Initial number of bogies: " + bogies.size());

        // UC2: Add passenger bogies
        bogies.add("Sleeper");
        bogies.add("AC Chair");
        bogies.add("First Class");

        System.out.println("\nPassenger bogies added:");
        System.out.println(bogies);

        // Remove a bogie (AC Chair)
        bogies.remove("AC Chair");
        System.out.println("\nAfter removing AC Chair:");
        System.out.println(bogies);

        // Check existence of Sleeper
        boolean exists = bogies.contains("Sleeper");
        System.out.println("\nDoes Sleeper exist? " + exists);

        // Final state
        System.out.println("\nFinal bogie list:");
        System.out.println(bogies);
    }
}