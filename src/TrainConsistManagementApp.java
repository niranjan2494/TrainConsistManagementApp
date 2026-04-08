import java.util.*;

// Goods Bogie class
class GoodsBogie {
    String type;
    String cargo;

    GoodsBogie(String type, String cargo) {
        this.type = type;
        this.cargo = cargo;
    }
}

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Create list of goods bogies
        List<GoodsBogie> goodsList = new ArrayList<>();

        goodsList.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsList.add(new GoodsBogie("Box", "Coal"));
        goodsList.add(new GoodsBogie("Flatbed", "Steel"));

        // UC12: Safety Check using allMatch()
        System.out.println("\n--- Safety Compliance Check ---");

        boolean isSafe = goodsList.stream()
                .allMatch(b ->
                        // Rule: Cylindrical → only Petroleum allowed
                        (!b.type.equals("Cylindrical") || b.cargo.equals("Petroleum"))
                );

        // Display result
        if (isSafe) {
            System.out.println("Train is SAFE and compliant.");
        } else {
            System.out.println("Train is NOT SAFE.");
        }
    }
}