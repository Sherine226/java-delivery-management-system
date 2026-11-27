/**
 * Represents the content of a box.
 * Each content has a cost and flight category.
 *
 * @author Sherine Lau
 * @version 1.0 - created the Content enum
 */
public enum Content {

    ELECTRONICS(3.5, FlightCategory.HAZARDOUS),
    LIQUIDS(2.5, FlightCategory.HAZARDOUS),

    GLASSWARE(2.0, FlightCategory.FRAGILE),
    PERISHABLES(2.0, FlightCategory.FRAGILE),

    CLOTHES(2.0, FlightCategory.STANDARD),
    DOCUMENTS(2.0, FlightCategory.STANDARD);

    private final double cost;
    private final FlightCategory category;

    /**
     * Creates a content item with its cost and category.
     *
     * @param cost the cost of the content
     * @param category the category of the content
     */
    Content(double cost, FlightCategory category) {
        this.cost = cost;
        this.category = category;
    }

    /**
     * Returns the flight category of this content.
     *
     * @return the flight category of the content
     */
    public FlightCategory getCategory() {
        return category;
    }

    /**
     * Returns the cost of this content.
     *
     * @return the cost value
     */
    public double getCost() {
        return cost;
    }


}