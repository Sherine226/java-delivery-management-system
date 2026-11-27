import java.util.ArrayList;
/**
 * The {@code Order} class represents an order in the drone logistics system.
 * <p>
 * An order contains a list of {@link Parcel} objects.
 * These parcels are used to calculate the total order cost
 * and determine the flight category of the order.
 * </p>
 * <p>
 * An order may contain a mix of {@link Box} and {@link Envelope} parcels.
 * </p>
 *
 * <p>
 * The order has the following rules:
 * <ul>
 *   <li>It must contain at least one parcel before it is confirmed.</li>
 *   <li>It can contain up to {@code MAX_PARCELS} parcels.</li>
 *   <li>Null parcels cannot be added.</li>
 * </ul>
 * </p>
 *
 * @author Sherine Lau
 * @version 1.0 - created the Order class with parcel storage,
 * cost calculation, and flight category determination
 */
public class Order {
    private Customer customer;
    private final ArrayList<Parcel> parcels;
    private static final int MAX_PARCELS = 5;

    /**
     * Default constructor that creates an order.
     * <p>
     * The order contain customer details and list of parcels
     * </p>
     */
    public Order() {
        this.customer = null;
        this.parcels = new ArrayList<Parcel>();
    }

    /**
     * Constructs an order with a customer.
     *
     * @param customer customer details
     */
    public Order(Customer customer) {
        setCustomer(customer);
        this.parcels = new ArrayList<Parcel>();
    }

    /**
     * Adds a parcel to the order.
     *
     * @param item new parcel added to order
     * @throws IllegalArgumentException if parcel is null or order is full
     */
    public void addParcel(Parcel item){
        if (item == null) {
            throw new IllegalArgumentException
                    ("Parcel cannot be null");
        }
        if( parcels.size() >= MAX_PARCELS){
            throw new IllegalArgumentException
                    ("Order cannot contain more than 5 parcels");
        }
        parcels.add(item);
    }

    /**
     * Calculates the total cost of all parcels in the order.
     *
     * @return the total cost of the order
     */
    public double calculateTotalCost(){
        double total = 0;
        for(int i = 0; i < parcels.size(); i++){
            total += parcels.get(i).calculateCost();
        }
        return total;
    }

    /**
     * Determines the flight category of the order.
     * <p>
     * The category is determined by checking the priority of each parcel
     * in the order.
     * If any parcel is hazardous, the order becomes hazardous.
     * If there are no hazardous parcels but there is a fragile parcel,
     * the order becomes fragile. Otherwise, it remains standard.
     * </p>
     *
     * @return the flight category of the order
     */
    public FlightCategory determineFlightCategory() {
        FlightCategory result = FlightCategory.STANDARD;
        // Find the highest risk category using the lowest priority number
        for (int i = 0; i < parcels.size(); i++) {
            if (parcels.get(i).getCategory().getPriority() < result.getPriority()) {
                result = parcels.get(i).getCategory();
            }
        }
        return result;
    }

    /**
     * Displays the parcel list sorted by type.
     *
     * @return the sorted parcel list as a string
     */
    public String displayParcelList() {
        ArrayList<Parcel> sortedList = sortParcelByType();
        String result = "";

        for (int i = 0; i < sortedList.size(); i++) {
            result += sortedList.get(i).toString() + "\n";
        }

        return result;
    }

    /**
     * Returns customer details
     *
     * @return customer details
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Returns the maximum number of parcels allowed in an order.
     *
     * @return the maximum number of parcels
     */
    public static int getMaxParcels()
    {
        return MAX_PARCELS;
    }

    /**
     * Returns a copy of the parcel list.
     *
     * @return a copy of the parcel list
     */
    public ArrayList<Parcel> getParcels() {
        return new ArrayList<Parcel>(parcels);
    }

    /**
     * Set new customer
     *
     * @param customer new customer
     * @throws IllegalArgumentException if customer is null
     */
    public void setCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }
        this.customer = customer;
    }

    /**
     * Sorts the parcels by type, with boxes displayed before envelopes.
     *
     * @return a sorted parcel list by type
     */
    public ArrayList<Parcel> sortParcelByType()
    {
        ArrayList<Parcel> sortedList = new ArrayList<Parcel>();
        // Add box parcels first
        for (int i = 0; i < parcels.size(); i++)
        {
            if (parcels.get(i) instanceof Box)
            {
                sortedList.add(parcels.get(i));
            }
        }
        // Add envelope parcels after boxes
        for (int i = 0; i < parcels.size(); i++)
        {
            if (parcels.get(i) instanceof Envelope)
            {
                sortedList.add(parcels.get(i));
            }
        }
        return sortedList;
    }

    /**
     * Returns a string representation of the order.
     * <p>
     * Includes the customer details, flight category,
     * order cost, and parcel list.
     * </p>
     *
     * @return a formatted string describing the order
     */
    @Override
    public String toString() {
        return customer + "\nFlight Category: " + determineFlightCategory() +
                "\nOrder cost: $" + calculateTotalCost() +
                "\nParcel list: " + "\n" + displayParcelList() ;
    }
}
