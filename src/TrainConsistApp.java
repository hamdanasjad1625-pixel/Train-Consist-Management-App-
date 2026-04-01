import java.util.LinkedHashSet;
import java.util.Set;

public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Create LinkedHashSet to store unique bogies while preserving insertion order
        Set<String> trainFormation = new LinkedHashSet<>();

        // Attach bogies to the train
        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        trainFormation.add("Guard");

        // Attempt to attach a duplicate bogie
        trainFormation.add("Sleeper"); // This will be ignored automatically

        // Display final train formation
        System.out.println("\nFinal train formation (duplicates removed, order preserved):");
        System.out.println(trainFormation);
    }
}