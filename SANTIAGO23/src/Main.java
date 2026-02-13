public class Main {

    public static void main(String[] args) {

        ClimateCenter center1 = ClimateCenter.getInstance("Global Climate Authority", 15.5);

        ClimateCenter center2 = ClimateCenter.getInstance("Another Center", 20.0);

        center1.displayInfo();

        if (center1 == center2) {
            System.out.println("Only one Climate Center instance exists.");
        }
    }
}

