/**
 * Represents the feature of an envelope.
 * Each feature has a cost and flight category.
 *
 * @author Sherine Lau
 * @version 1.0 - created the EnvelopeFeature enum
 */
public enum EnvelopeFeature {
    TAMPER_EVIDENT(6.8, FlightCategory.HAZARDOUS),
    WATERPROOF(5.2, FlightCategory.HAZARDOUS),
    CONFIDENTIAL(5.2, FlightCategory.FRAGILE),
    STANDARD(4.0, FlightCategory.STANDARD);

    private final double cost;
    private final FlightCategory category;

    /**
     * Creates an envelope feature with its cost and category.
     *
     * @param cost the cost of the feature
     * @param category the category of the feature
     */
    EnvelopeFeature(double cost, FlightCategory category) {
        this.cost = cost;
        this.category = category;
    }

    /**
     * Returns the flight category of the feature.
     *
     * @return the flight category of the feature
     */
    public FlightCategory getCategory() {
        return category;
    }

    /**
     * Returns the cost value of the feature.
     *
     * @return the cost value
     */
    public double getCost() {
        return cost;
    }


}