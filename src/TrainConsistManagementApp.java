import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Set;
import java.util.LinkedList;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // UC1: Initialize Train
        System.out.println("=== Train Consist Management App ===");

        List<String> trainConsist = new ArrayList<>();
        System.out.println("Train consist initialized.");
        System.out.println("Initial bogie count: " + trainConsist.size());

        // UC2: ArrayList Operations
        System.out.println("\n--- Adding Passenger Bogies ---");

        trainConsist.add("Sleeper");
        trainConsist.add("AC Chair");
        trainConsist.add("First Class");

        System.out.println("Bogies after addition: " + trainConsist);

        trainConsist.remove("AC Chair");

        if (trainConsist.contains("Sleeper")) {
            System.out.println("Sleeper bogie exists in the train.");
        }

        System.out.println("Final Train Consist: " + trainConsist);

        // UC3: HashSet for Unique IDs
        System.out.println("\n--- Tracking Unique Bogie IDs ---");

        Set<Integer> bogieIDs = new HashSet<>();
        bogieIDs.add(101);
        bogieIDs.add(102);
        bogieIDs.add(103);
        bogieIDs.add(102); // duplicate

        System.out.println("Unique Bogie IDs: " + bogieIDs);

        // UC4: LinkedList for Ordered Bogies
        System.out.println("\n--- Maintaining Ordered Train Consist (LinkedList) ---");

        LinkedList<String> linkedTrain = new LinkedList<>();

        // Add bogies
        linkedTrain.add("Engine");
        linkedTrain.add("Sleeper");
        linkedTrain.add("AC");
        linkedTrain.add("Cargo");
        linkedTrain.add("Guard");

        System.out.println("Initial Linked Train: " + linkedTrain);

        // Insert Pantry Car at position 2
        linkedTrain.add(2, "Pantry Car");

        System.out.println("After inserting Pantry Car: " + linkedTrain);

        // Remove first and last
        linkedTrain.removeFirst();
        linkedTrain.removeLast();

        // Final list
        System.out.println("Final Ordered Train Consist: " + linkedTrain);
    }
}