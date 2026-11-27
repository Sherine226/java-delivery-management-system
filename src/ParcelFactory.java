/**
 * The {@code ParcelFactory} class creates parcel objects
 * for the drone logistics system.
 * <p>
 * This class is used to create specific parcel types, such as {@link Box}
 * and {@link Envelope}, without creating them directly in the system manager.
 * </p>
 *
 * @author Sherine Lau
 * @version 1.0 - created the ParcelFactory class
 */
public class ParcelFactory {

    /**
     * Creates and returns a new box parcel.
     *
     * @return a new {@link Box} object
     */
    public Box createBox() {
        return new Box();
    }

    /**
     * Creates and returns a new envelope parcel with the specified feature.
     *
     * @param feature the feature of the envelope
     * @return a new {@link Envelope} object
     */
    public Envelope createEnvelope(EnvelopeFeature feature) {
        return new Envelope(feature);
    }

}
