import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Step 1: Create appliances
        SmartFridge fridge = new SmartFridge(1.5, true);
        SmartAC ac = new SmartAC(10.0, true);
        SmartLight light = new SmartLight(0.2, true);

        // Step 2: Add appliances to monitor
        EnergyUsageMonitor monitor = new EnergyUsageMonitor();
        monitor.addAppliance(fridge);
        monitor.addAppliance(ac);
        monitor.addAppliance(light);

        //  Output 1: Energy Consumption Report
        System.out.println("\n--- Energy Consumption Report ---");
        monitor.printConsumptionReport();

        //  Output 2: Forecast & Suggestion
        BasicEnergySavingStrategy basic = new BasicEnergySavingStrategy(monitor.getAppliances());
        basic.suggestEnergySaving();

        //  Output 3: Dynamic Optimization
        basic.adjustSettings();

        //  Output 4: Renewable Energy Integration
        RenewableEnergyManager solar = new RenewableEnergyManager();
        double solarForecast = solar.monitorSolarPanelEnergy();
        double predictedUsage = monitor.forecastEnergyConsumption();  // real prediction method
        solar.storeExcessEnergy(solarForecast, predictedUsage);

        //  Output 5: Notification for High Usage
        double currentUsage = monitor.getTotalEnergyConsumption();
        NotificationSystem.sendEnergyAlert(currentUsage);

        //  Output 6: Full System Report (re-using methods)
        System.out.println("\n--- Full System Report ---");
        monitor.printConsumptionReport();
        basic.suggestEnergySaving();
        solar.storeExcessEnergy(solarForecast, predictedUsage);
        NotificationSystem.sendEnergyAlert(currentUsage);

        //  Output 7: AI-enhanced prediction & suggestions
        AIEnhancedEnergySavingStrategy ai = new AIEnhancedEnergySavingStrategy(monitor.getAppliances());
        ai.analyzeUsagePatterns();

        //  Output 8: Alert & user suggestions if usage exceeds 11.0 kWh
        monitor.generateUsageAlert(11.0);

        //  Output 9: Real-Time Adjustment (SmartAC)
        double totalBefore = monitor.getTotalEnergyConsumption();
        if (totalBefore > 12.8) {
            System.out.println("\nCurrent energy consumption: " + totalBefore + " kWh (Above Threshold)");
            ac.adjustThermostat();  // changes SmartAC’s internal energy value
            double totalAfter = monitor.getTotalEnergyConsumption();
            if (totalAfter != totalBefore) {
                System.out.println("New total energy consumption: " + totalAfter + " kWh");
            }
        }

        //  Output 10: Weekly Energy Consumption Trend
        double[] weeklyUsage = {3.8, 3.9, 3.7, 3.9, 3.8, 3.9, 3.85};
        WeeklyTrendAnalyzer analyzer = new WeeklyTrendAnalyzer(weeklyUsage);
        analyzer.printWeeklyTrend();
    }
}