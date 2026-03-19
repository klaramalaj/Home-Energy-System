public abstract class SmartAppliance implements EnergySensor {
    protected String applianceType;
    protected double energyConsumption;
    protected boolean isOn;

    public SmartAppliance(String applianceType, double energyConsumption, boolean isOn) {
        this.applianceType = applianceType;
        this.energyConsumption = energyConsumption;
        this.isOn = isOn;
    }

    public String getApplianceType() {
        return applianceType;
    }

    public double getEnergyConsumption() {
        return energyConsumption;
    }

    @Override
    public boolean getCurrentEnergyUsage() {
        return isOn;
    }

    @Override
    public double measureEnergyConsumption() {
        return isOn ? energyConsumption : 0.0;
    }
}