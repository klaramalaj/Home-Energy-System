public class SmartAC extends SmartAppliance {
    private boolean adjusted = false;

    public SmartAC(double energyConsumption, boolean isOn) {
        super("SmartAC", energyConsumption, isOn);
    }

    public void adjustThermostat() {
        if (isOn && !adjusted) {
            System.out.println("Adjusting SmartAC settings...");
            System.out.println("Setting the thermostat to 24°C to save energy.");

            // Simulate reducing energy usage
            energyConsumption = 8.7;
            adjusted = true;

            System.out.println("Current energy consumption after adjustment: " + energyConsumption + " kWh (Optimized)");
            System.out.println("Recommendation: Keep the thermostat at this setting to save an additional 1.5 kWh/day.");
        } else if (adjusted) {
            System.out.println("Thermostat is already adjusted.");
        } else {
            System.out.println("SmartAC is off. No adjustment needed.");
        }
    }
}