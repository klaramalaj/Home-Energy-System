import java.util.ArrayList;

public class AIEnhancedEnergySavingStrategy extends EnergyOptimizationStrategy {

    public AIEnhancedEnergySavingStrategy(ArrayList<SmartAppliance> appliances) {
        super(appliances);
    }

    @Override
    public double predictEnergyUsage() {
        double base = 0;
        double fluctuation = 0;

        for (SmartAppliance a : appliances) {
            base += a.measureEnergyConsumption();

            switch (a.getApplianceType()) {
                case "SmartAC":
                    fluctuation += 1.5;  // Simulate AC load variation
                    break;
                case "SmartFridge":
                    fluctuation += 0.5;  // Fridges are stable
                    break;
                case "SmartLight":
                    fluctuation += 0.2;  // Lights fluctuate slightly
                    break;
                default:
                    fluctuation += 0.3;  // Default small buffer
            }
        }

        double predicted = base + fluctuation;
        predicted = Math.round(predicted * 10.0) / 10.0;  // round to 1 decimal place
        return predicted;
    }

    public void analyzeUsagePatterns() {
        double predicted = predictEnergyUsage();

        System.out.println("\nAnalyzing energy usage patterns...");
        System.out.println("Predicted energy consumption: " + predicted + " kWh for the next 24 hours.");
        System.out.println("Recommendation:");
        System.out.println("1. Reduce the temperature of the SmartAC during the night.");
        System.out.println("2. Turn off the SmartLight when not in use.");
        System.out.println("These actions could save approximately 2.5 kWh per day.");
    }

    @Override
    public void suggestEnergySaving() {
        analyzeUsagePatterns();
    }

    @Override
    public void adjustSettings() {

    }
}