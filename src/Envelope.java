/**
 * The {@code Envelope} class represents an envelope parcel
 * in the drone logistics system.
 * <p>
 * An envelope has one {@link EnvelopeFeature}.
 * This feature is used to calculate the total parcel cost
 * and determine the flight category of the envelope.
 * </p>
 *
 * <p>
 * If no feature is provided, the envelope is treated as
 * a standard envelope.
 * </p>
 *
 * @author Sherine Lau
 * @version 1.0 - created the Envelope class with feature and cost calculation
 */
public class Envelope extends Parcel {
    private EnvelopeFeature feature;

    /**
     * Default constructor that creates a standard envelope parcel.
     * <p>
     * The envelope starts with the standard feature and
     * a standard flight category.
     * </p>
     */
    public Envelope() {
        super();
        this.feature = EnvelopeFeature.STANDARD;
    }

    /**
     * Constructs an envelope parcel with a specified feature.
     *
     * @param feature the feature of the envelope
     */
    public Envelope(EnvelopeFeature feature) {
        super();
        setFeature(feature);
    }

    /**
     * Calculates the total cost of the envelope.
     * <p>
     * The total cost is calculated by adding the base parcel cost
     * to the cost of envelope feature.
     * </p>
     *
     * @return the total cost of the envelope
     */
    @Override
    public double calculateCost() {
        return getBaseCost() + feature.getCost();
    }

    /**
     * Returns the feature of the envelope.
     *
     * @return the envelope feature
     */
    public EnvelopeFeature getFeature() {
        return feature;
    }

    /**
     * Sets the feature of the envelope.
     * <p>
     * If the given feature is null, the feature is set to standard.
     * The flight category is then updated based on the selected feature.
     * </p>
     *
     * @param feature the new envelope feature
     */
    public void setFeature(EnvelopeFeature feature) {
        if (feature == null) {
            this.feature = EnvelopeFeature.STANDARD;
        } else {
            this.feature = feature;
        }
        // Set the category based on the selected feature
        this.category = this.feature.getCategory();
    }

    /**
     * Returns a string representation of the envelope.
     * <p>
     * Includes the envelope feature, flight category, base cost, and parcel cost.
     * </p>
     *
     * @return a formatted string describing the envelope
     */
    @Override
    public String toString() {
        return "\nEnvelope"
                + "\nEnvelope Feature: " + feature
                + "\n" + super.toString()
                + "\nParcel Cost: $" + calculateCost();
    }
}
