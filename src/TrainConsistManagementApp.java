import java.util.Arrays;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Array of bogie names
        String[] bogieNames = {"Sleeper", "AC Chair", "First Class", "Cargo", "Guard"};

        // Before sorting
        System.out.println("\n--- Before Sorting ---");
        System.out.println(Arrays.toString(bogieNames));

        // Sorting using Arrays.sort()
        Arrays.sort(bogieNames);

        // After sorting
        System.out.println("\n--- After Sorting (Alphabetical Order) ---");
        System.out.println(Arrays.toString(bogieNames));
    }
}