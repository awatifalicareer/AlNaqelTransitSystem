import java.util.logging.Logger;
import java.time.LocalDateTime;

public class AlNaqelLoggingService {
    private static final Logger logger = Logger.getLogger(AlNaqelLoggingService.class.getName());

    // Checkpoint 1: Card Tap-In
    public void logTapIn(String cardId, String stationId, double currentBalance) {
        logger.info(String.format(
                "[TAP-IN][SUCCESS] Timestamp: %s | Card ID: %s | Station: %s | Pre-Hold Balance: AED %.2f | Action: Holding Max Fare AED 3.20",
                LocalDateTime.now(), cardId, stationId, currentBalance
        ));
    }

    // Checkpoint 2: Zone & Fare Optimization
    public void logZoneCalculation(String cardId, int entryZone, int exitZone, double calculatedFare) {
        logger.info(String.format(
                "[FARE-ENGINE][ZONES] Timestamp: %s | Card ID: %s | Route: Zone %d -> Zone %d | Optimized Actual Fare: AED %.2f",
                LocalDateTime.now(), cardId, entryZone, exitZone, calculatedFare
        ));
    }

    // Checkpoint 3: Card Tap-Out
    public void logTapOutSuccess(String cardId, String stationId, double finalBalance) {
        logger.info(String.format(
                "[TAP-OUT][SUCCESS] Timestamp: %s | Card ID: %s | Station: %s | Adjusted Post-Journey Balance: AED %.2f",
                LocalDateTime.now(), cardId, stationId, finalBalance
        ));
    }

    // Checkpoint 4: Missing Tap-Out Penalty Anomaly
    public void logMissingTapOutAnomaly(String cardId, String lastInwardStation) {
        logger.warning(String.format(
                "[TRANSIT-ANOMALY][MISSING-TAP-OUT] Timestamp: %s | Card ID: %s | Last Known Location: %s | Penalty Action: Retaining Maximum Hold Fare of AED 3.20 permanently.",
                LocalDateTime.now(), cardId, lastInwardStation
        ));
    }
}
