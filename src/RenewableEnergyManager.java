public class RenewableEnergyManager {

    public double monitorSolarPanelEnergy() {
        // Could also simulate weather-based forecast
        System.out.println("Solar energy forecast for tomorrow: 5.0 kWh");
        return 5.0;
    }

    public void storeExcessEnergy(double solarProduced, double forecastedUsage) {
        System.out.println("Current home usage forecasted to be: " + forecastedUsage + " kWh");

        System.out.println("Energy Management System Output:");
        if (solarProduced >= forecastedUsage) {
            System.out.println("\"You have enough solar energy to meet your usage for tomorrow. Excess energy will be stored.\"");
        } else {
            System.out.println("\"Solar energy will partially cover your usage. Consider additional savings measures.\"");
        }
    }
}