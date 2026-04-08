import java.util.*;
import java.util.stream.Collectors;

// Bogie class
class Bogie {
    String name;
    int capacity;
    String type;

    Bogie(String name, int capacity, String type) {
        this.name = name;
        this.capacity = capacity;
        this.type = type;
    }

    @Override
    public String toString() {
        return name + " (" + capacity + ")";
    }
}

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Create Bogie List
        List<Bogie> bogieList = new ArrayList<>();

        bogieList.add(new Bogie("Sleeper", 72, "Passenger"));
        bogieList.add(new Bogie("AC Chair", 60, "Passenger"));
        bogieList.add(new Bogie("First Class", 40, "Passenger"));
        bogieList.add(new Bogie("Cargo", 100, "Goods"));

        // UC10: Total Capacity using reduce()
        System.out.println("\n--- Total Seating Capacity ---");

        int totalCapacity = bogieList.stream()
                .map(b -> b.capacity)          // extract capacity
                .reduce(0, Integer::sum);      // sum all values

        System.out.println("Total Capacity: " + totalCapacity);
    }
}