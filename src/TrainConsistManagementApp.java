import java.util.Scanner;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Array of bogie IDs (unsorted)
        String[] bogieIDs = {"B101", "B205", "B309", "B450", "B512"};

        Scanner sc = new Scanner(System.in);

        // Input search key
        System.out.print("Enter Bogie ID to search: ");
        String key = sc.nextLine();

        boolean found = false;

        // Linear Search
        for (String id : bogieIDs) {
            if (id.equals(key)) {
                found = true;
                break; // early termination
            }
        }

        // Display result
        if (found) {
            System.out.println("Bogie ID found!");
        } else {
            System.out.println("Bogie ID not found.");
        }

        sc.close();
    }
}