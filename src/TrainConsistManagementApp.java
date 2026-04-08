import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // UC1: Initialize Train
        System.out.println("=== Train Consist Management App ===");

        List<String> trainConsist = new ArrayList<>();
        System.out.println("Train consist initialized.");
        System.out.println("Initial bogie count: " + trainConsist.size());

        // UC2: Add Passenger Bogies
        System.out.println("\n--- Adding Passenger Bogies ---");

        trainConsist.add("Sleeper");
        trainConsist.add("AC Chair");
        trainConsist.add("First Class");

        System.out.println("Bogies after addition: " + trainConsist);

        System.out.println("\n--- Removing a Bogie (AC Chair) ---");
        trainConsist.remove("AC Chair");

        System.out.println("\n--- Checking Bogie Existence ---");
        if (trainConsist.contains("Sleeper")) {
            System.out.println("Sleeper bogie exists in the train.");
        }

        System.out.println("\nFinal Train Consist: " + trainConsist);

        // UC3: Track Unique Bogie IDs using HashSet
        System.out.println("\n--- Tracking Unique Bogie IDs ---");

        // Create HashSet for unique IDs
        Set<Integer> bogieIDs = new HashSet<>();

        // Adding bogie IDs (with duplicates)
        bogieIDs.add(101);
        bogieIDs.add(102);
        bogieIDs.add(103);
        bogieIDs.add(102); // duplicate
        bogieIDs.add(101); // duplicate

        // Display unique IDs
        System.out.println("Unique Bogie IDs: " + bogieIDs);
    }
}