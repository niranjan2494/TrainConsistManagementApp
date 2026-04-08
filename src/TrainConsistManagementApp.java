import java.util.*;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Empty bogie list
        List<String> bogieList = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Bogie ID to search: ");
        String key = sc.nextLine();

        try {
            // Validation check (Fail-Fast)
            if (bogieList.isEmpty()) {
                throw new IllegalStateException("No bogies available for search!");
            }

            // Search logic (Linear Search)
            boolean found = false;
            for (String id : bogieList) {
                if (id.equals(key)) {
                    found = true;
                    break;
                }
            }

            if (found) {
                System.out.println("Bogie ID found!");
            } else {
                System.out.println("Bogie ID not found.");
            }

        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}