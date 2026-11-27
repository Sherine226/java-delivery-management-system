/**
 * The {@code Parcel} abstract class represents a parcel in an order.
 * <p>
 * A parcel can a be box or an envelope. Each parcel have a base cost
 * and a flight category.
 * Each subclass has its own cost calculation.
 * </p>
 *
 * @author Sherine Lau
 * @version 1.0 - created the abstract Parcel class
 */
public abstract class Parcel implements CostCalculation{
    protected FlightCategory category;
    private static final double BASE_COST = 11.50;

    /**
     * Default constructor that initializes a parcel
     * with a standard flight category.
     */
    public Parcel() {
        this.category = FlightCategory.STANDARD;
    }

    /**
     * Constructs a parcel with specified flight category.
     *
     * @param category the flight category of the parcel
     */
    public Parcel(FlightCategory category) {
        setCategory(category);
    }


    /**
     * Returns the base cost of the parcel.
     *
     * @return the base cost
     */
    public double getBaseCost() {
        return BASE_COST;
    }

    /**
     * Returns the flight category of the parcel.
     *
     * @return the flight category
     */
    public FlightCategory getCategory() {
        return category;
    }

    /**
     * Set the flight category of the parcel.
     *
     * @param category the new flight category
     * @throws IllegalArgumentException if the category is null
     */
    public void setCategory(FlightCategory category) {
        if (category == null) {
            throw new IllegalArgumentException("Category cannot be null");
        }
        this.category = category;
    }

    /**
     * Returns a string representation of the parcel.
     * <p>
     * Includes the flight category and base cost.
     * </p>
     *
     * @return the parcel details as a string
     */
    @Override
    public String toString() {
        return "Flight Category: " + category
                + "\nBase cost: $" + getBaseCost();
    }

}
