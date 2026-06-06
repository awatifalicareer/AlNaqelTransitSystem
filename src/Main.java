public class Main {
    public static void main(String[] args) {
        // Initialize your logging service
        AlNaqelLoggingService loggingService = new AlNaqelLoggingService();

        System.out.println("=== STARTING AL-NAQEL TRANSIT ENGINE SIMULATION ===\n");

        // ----------------------------------------------------
        // SIMULATION 1: Rail Journey - 2 Zones including Zone 1 (e.g., Zone 1 to Zone 2)
        // ----------------------------------------------------
        String card1 = "CARD-10023";
        String entryStation1 = "Al Gubaiba (Zone 1)";
        String exitStation1 = "Jumeirah (Zone 2)";
        double initialBalance1 = 15.00;

        // 1. Tap In
        loggingService.logTapIn(card1, entryStation1, initialBalance1);

        // 2. Select strategy & compute optimized fare
        FareStrategy railStrategy = new RailFareStrategy();
        double calculatedFare1 = railStrategy.calculateFare(1, 2);
        loggingService.logZoneCalculation(card1, 1, 2, calculatedFare1);

        // 3. Tap Out
        double finalBalance1 = initialBalance1 - calculatedFare1;
        loggingService.logTapOutSuccess(card1, exitStation1, finalBalance1);

        System.out.println("\n----------------------------------------------------\n");

        // ----------------------------------------------------
        // SIMULATION 2: Bus Journey flat rate rule (Zone 2 to Zone 3)
        // ----------------------------------------------------
        String card2 = "CARD-55412";
        String busStopEntry = "Station A (Zone 2)";
        double initialBalance2 = 5.50;

        loggingService.logTapIn(card2, busStopEntry, initialBalance2);

        FareStrategy busStrategy = new BusFareStrategy();
        double calculatedFare2 = busStrategy.calculateFare(2, 3);
        loggingService.logZoneCalculation(card2, 2, 3, calculatedFare2);

        double finalBalance2 = initialBalance2 - calculatedFare2;
        loggingService.logTapOutSuccess(card2, "Station B (Zone 3)", finalBalance2);

        System.out.println("\n----------------------------------------------------\n");

        // ----------------------------------------------------
        // SIMULATION 3: Transit Anomaly (Missing Tap-Out)
        // ----------------------------------------------------
        String card3 = "CARD-99011";
        loggingService.logTapIn(card3, "Union Square (Zone 1)", 20.00);
        // Commuter walks out without tapping out...
        loggingService.logMissingTapOutAnomaly(card3, "Union Square (Zone 1)");

        System.out.println("\n=== SIMULATION COMPLETE ===");
    }
}