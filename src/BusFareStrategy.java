public class BusFareStrategy implements FareStrategy {
    @Override
    public double calculateFare(int entryZone, int exitZone) {
        return 1.80; // Fixed flat rate for any bus journey from Section 2.2
    }
}