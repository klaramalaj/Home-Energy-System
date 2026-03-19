public class WeeklyTrendAnalyzer {
    private double[] dailyUsage;

    public WeeklyTrendAnalyzer(double[] dailyUsage) {
        this.dailyUsage = dailyUsage;
    }

    public void printWeeklyTrend() {
        System.out.println("\n--- Weekly Energy Consumption Trend ---");

        double total = 0;
        for (int i = 0; i < dailyUsage.length; i++) {
            System.out.println("Day " + (i + 1) + ": " + dailyUsage[i] + " kWh");
            total += dailyUsage[i];
        }

        double average = total / dailyUsage.length;
        System.out.printf("Average daily consumption: %.2f kWh\n", average);
    }
}