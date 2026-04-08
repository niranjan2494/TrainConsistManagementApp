import java.util.*;
import java.util.stream.Collectors;

// Bogie class
class Bogie {
    String name;
    int capacity;

    Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return name + " (" + capacity + ")";
    }
}

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // UC7: Create Bogie List
        List<Bogie> bogieList = new ArrayList<>();

        bogieList.add(new Bogie("Sleeper", 72));
        bogieList.add(new Bogie("AC Chair", 60));
        bogieList.add(new Bogie("First Class", 40));

        // UC8: Filter using Stream
        System.out.println("\n--- Filtering Bogies with Capacity > 60 ---");

        List<Bogie> filteredBogies = bogieList.stream()
                .filter(b -> b.capacity > 60)   // condition
                .collect(Collectors.toList());  // collect result

        // Display filtered bogies
        for (Bogie b : filteredBogies) {
            System.out.println(b);
        }
    }
}