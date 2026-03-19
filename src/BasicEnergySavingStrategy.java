import java.util.ArrayList;

public class BasicEnergySavingStrategy extends EnergyOptimizationStrategy {

    public BasicEnergySavingStrategy(ArrayList<SmartAppliance> appliances) {
        super(appliances);
    }

    @Override
    public double predictEnergyUsage() {
        double total = 0;
        for (SmartAppliance a : appliances) {
            total += a.measureEnergyConsumption();
        }
        return total;
    }

    @Override
    public void suggestEnergySaving() {
        double prediction = predictEnergyUsage();
        System.out.println("Predicted energy consumption for tomorrow: " + prediction + " kWh");

        for (SmartAppliance a : appliances) {
            if (a.getApplianceType().equals("SmartAC") && a.getCurrentEnergyUsage()) {
                System.out.println("Recommendation: Turn off the SmartAC during non-peak hours to save 0.5 kWh.");
                return;
            }
        }

        System.out.println("Recommendation: Consider turning off unused appliances.");
    }

    @Override
    public void adjustSettings() {
        double currentUsage = 0;
        SmartAC ac = null;

        for (SmartAppliance a : appliances) {
            currentUsage += a.measureEnergyConsumption();
            if (a instanceof SmartAC) {
                ac = (SmartAC) a;
            }
        }

        if (currentUsage > 12.0 && ac != null && ac.getCurrentEnergyUsage()) {
            System.out.println("\nEnergy usage is above threshold: " + currentUsage + " kWh");
            System.out.println("Energy-saving suggestion: Consider turning off some appliances or adjusting the thermostat settings to save energy.");
            ac.adjustThermostat();
        } else {
            System.out.println("\nEnergy usage is within acceptable limits: " + currentUsage + " kWh");
        }
    }
}