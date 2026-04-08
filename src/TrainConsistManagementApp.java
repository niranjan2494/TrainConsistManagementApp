import java.util.*;

// Bogie class (Custom Object)
class Bogie {
    String name;
    int capacity;

    // Constructor
    Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    // Display format
    @Override
    public String toString() {
        return name + " (" + capacity + ")";
    }
}

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // UC7: Sorting Bogies using Comparator
        System.out.println("\n--- Sorting Bogies by Capacity ---");

        // Create List of Bogie objects
        List<Bogie> bogieList = new ArrayList<>();

        // Add bogies
        bogieList.add(new Bogie("Sleeper", 72));
        bogieList.add(new Bogie("AC Chair", 60));
        bogieList.add(new Bogie("First Class", 40));

        // Sort using Comparator (ascending order of capacity)
        bogieList.sort(Comparator.comparingInt(b -> b.capacity));

        // Display sorted bogies
        for (Bogie b : bogieList) {
            System.out.println(b);
        }
    }
}