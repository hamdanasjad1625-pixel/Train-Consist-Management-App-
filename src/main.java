import java.util.HashSet;
import java.util.Set;

public class TrainConsistApp {

    private TrainConsistApp() {
    }

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Create a HashSet to store unique bogie IDs
        Set<String> bogieIds = new HashSet<>();

        // Add bogie IDs, including duplicates
        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG103");
        bogieIds.add("BG101"); // duplicate
        bogieIds.add("BG102"); // duplicate

        System.out.println("\nBogie IDs added (with duplicates):");
        System.out.println("[BG101, BG102, BG103, BG101, BG102]");

        // Display unique bogie IDs (duplicates removed automatically)
        System.out.println("\nUnique Bogie IDs (duplicates removed automatically):");
        System.out.println(bogieIds);
    }

    public static TrainConsistApp createTrainConsistApp() {
        return new TrainConsistApp();
    }
}