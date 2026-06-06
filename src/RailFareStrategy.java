public class RailFareStrategy implements FareStrategy {
    @Override
    public double calculateFare(int entryZone, int exitZone) {
        // Count how many total unique zones are touched in this journey
        int zonesTouched = Math.abs(exitZone - entryZone) + 1;

        boolean includesZone1 = (entryZone == 1 || exitZone == 1);

        if (zonesTouched == 1) {
            if (includesZone1) {
                return 2.50; // Anywhere in Zone 1
            } else {
                return 2.00; // Any one zone outside Zone 1
            }
        } else if (zonesTouched == 2) {
            if (includesZone1) {
                return 3.00; // Any two zones including Zone 1
            } else {
                return 2.25; // Any two zones excluding Zone 1
            }
        } else {
            return 3.20; // 3 or more zones (Caps at maximum possible transit fare)
        }
    }
}