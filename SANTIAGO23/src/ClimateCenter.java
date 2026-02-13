public class ClimateCenter {

    private static ClimateCenter instance;

    private String centerName;
    private double globalTemperature;

    private ClimateCenter(String centerName, double globalTemperature) {
        this.centerName = centerName;
        this.globalTemperature = globalTemperature;
    }

    public static ClimateCenter getInstance(String centerName, double globalTemperature) {
        if (instance == null) {
            instance = new ClimateCenter(centerName, globalTemperature);
        }
        return instance;
    }

    public void displayInfo() {
        System.out.println("Center: " + centerName);
        System.out.println("Global Temperature: " + globalTemperature + "°C");
    }
}

