import java.util.ArrayList;

public abstract class EnergyOptimizationStrategy {
    protected ArrayList<SmartAppliance> appliances;

    public EnergyOptimizationStrategy(ArrayList<SmartAppliance> appliances) {
        this.appliances = appliances;
    }

    public abstract void suggestEnergySaving();

    public abstract void adjustSettings();

    public abstract double predictEnergyUsage();
}