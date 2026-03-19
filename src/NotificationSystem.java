public class NotificationSystem {

    public static void sendEnergyAlert(double usage) {
        System.out.println("\nAlert: You are consuming more energy than usual! Consider turning off unused appliances or adjusting settings.");
    }

    public static void sendCustomAlert(String message) {
        System.out.println("\nAlert: " + message);
    }
}