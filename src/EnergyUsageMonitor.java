import java.util.ArrayList;

public class EnergyUsageMonitor {
    private ArrayList<SmartAppliance> appliances;

    public EnergyUsageMonitor() {
        appliances = new ArrayList<>();
    }

    public void addAppliance(SmartAppliance appliance) {
        appliances.add(appliance);
    }

    public ArrayList<SmartAppliance> getAppliances() {
        return appliances;
    }

    public double forecastEnergyConsumption() {
        double base = getTotalEnergyConsumption();
        double forecast = base * 1.1;
        return Math.floor(forecast * 10.0) / 10.0;  // round down to nearest 0.1
    }

    public double getTotalEnergyConsumption() {
        double total = 0;
        for (SmartAppliance a : appliances) {
            total += a.measureEnergyConsumption();
        }
        return total;
    }

    public void printConsumptionReport() {
        System.out.println("Total energy consumption: " + getTotalEnergyConsumption() + " kWh");
        for (SmartAppliance a : appliances) {
            System.out.println("Appliance: " + a.getApplianceType());
            System.out.println("Current Energy Consumption: " + a.measureEnergyConsumption() + " kWh");
            System.out.println("Current Status: " + (a.getCurrentEnergyUsage() ? "On" : "Off"));
        }
    }

    public void generateUsageAlert(double threshold) {
        double usage = getTotalEnergyConsumption();

        if (usage > threshold) {
            System.out.println("\nCurrent energy usage: " + usage + " kWh (High Usage)");
            NotificationSystem.sendEnergyAlert(usage);
            System.out.println("Energy-saving suggestion:");
            System.out.println("- Turn off SmartFridge during non-peak hours.");
            System.out.println("- Reduce the usage of SmartAC to save 1 kWh/day.");
        } else {
            System.out.println("\nCurrent energy usage: " + usage + " kWh (Normal)");
        }
    }
}