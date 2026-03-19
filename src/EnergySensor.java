public interface EnergySensor {
    double measureEnergyConsumption();  // returns how much energy the appliance uses
    boolean getCurrentEnergyUsage();    // true if it's on, false if it's off
}