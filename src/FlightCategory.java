/**
 * Represents the flight category of a parcel or order.
 * Each category has a priority value used to decide
 * the highest risk category.
 *
 * @author Sherine Lau
 * @version 1.0 - created the FlightCategory enum
 */
public enum FlightCategory {
    HAZARDOUS(1),
    FRAGILE(2),
    STANDARD(3);
    // Lower number means higher priority.
    private final int priority;

    /**
     * Creates a flight category with a priority value.
     *
     * @param priority the priority of the category
     */
    FlightCategory(int priority) {
        this.priority = priority;
    }

    /**
     * Returns the priority of this flight category
     *
     * @return the priority value
     */
    public int getPriority() {
        return priority;
    }
}