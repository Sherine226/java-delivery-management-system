import java.util.LinkedList;
import java.util.Queue;

/**
 * Manages the core activities of the drone logistics system.
 * <p>
 * This class controls the overall system flow, including customer creation,
 * address creation, order creation, parcel handling,
 * order confirmation, and
 * menu display.
 * </p>
 *
 * <p>
 * The manager coordinates interactions between customers,
 * orders, parcels, the parcel factory, and the console input/output system.
 * It runs the main menu loop, stores orders in a queue,
 * delivers orders using first-in-first-out order, and checks the drone
 * parcel capacity.
 * </p>
 *
 * <p>
 * Key responsibilities include:
 * <ul>
 *     <li>Creating customer orders</li>
 *     <li>Delivering orders in first-in-first-out order</li>
 *     <li>Handling parcels in an order</li>
 *     <li>Displaying the delivery queue</li>
 *     <li>Creating parcels through the parcel factory</li>
 * </ul>
 * </p>
 *
 * @author Sherine Lau
 * @version 1.0 - created the DroneSystemManage class
 */
public class DroneSystemManage {
    private final ConsoleIO console;
    private final Queue<Order> orders;
    private final ParcelFactory parcelFactory;
    private static final int DRONE_CAPACITY = 5;

    /**
     * Default constructor that initializes the console input/output system
     * and order queue and parcel factory.
     */
    public DroneSystemManage() {
        console = new ConsoleIO();
        orders = new LinkedList<Order>();
        parcelFactory = new ParcelFactory();
    }

    /**
     * Constructs a manager with a specified console input/output object.
     * <p>
     * The order queue and parcel factory are initialized by this constructor.
     * </p>
     * @param console the console input/output object
     * @throws IllegalArgumentException if console is null
     */
    public DroneSystemManage(ConsoleIO console) {
        if (console == null) {
            throw new IllegalArgumentException("Console cannot be null");
        }
        this.console = console;
        this.orders = new LinkedList<Order>();
        this.parcelFactory = new ParcelFactory();
    }

    /**
     * Creates an order and adds it to the delivery queue if it is valid.
     * <p>
     * The order is only added if it is not null and the drone queue has enough
     * remaining parcel capacity.
     * </p>
     */
    public void addOrderToQueue() {
        Order order = createOrder();
        // A null order means the user dismissed the order
        if (order == null) {
            console.display("No order was added.");
            return;
        }

        int totalParcels = calculateTotalParcelsInQueue();
        int newOrderParcels = order.getParcels().size();
        // Check that the new order does not exceed the drone queue capacity
        if (totalParcels + newOrderParcels > DRONE_CAPACITY) {
            console.display("Order was not added. " +
                    "Drone queue cannot contain more than " +
                    DRONE_CAPACITY + " parcels.");
            return;
        }

        orders.add(order);
        console.display("Order added successfully.");
    }

    /**
     * Adds parcels to the given order until the user completes the order or
     * the remaining drone capacity is reached.
     * <p>
     * This method repeatedly asks the user to choose a parcel type. If a parcel is
     * created, it is added to the order. If the user chooses to complete the order,
     * the loop stops.
     * </p>
     *
     * @param order the order that parcels will be added to
     * @param remainingCapacity the remaining parcel capacity in the drone queue
     */
    private void addParcelsToOrder(Order order, int remainingCapacity)
    {
        boolean addingParcel = true;

        while (addingParcel && order.getParcels().size() < remainingCapacity)
        {
            Parcel parcel = handleParcelType();
            // A null parcel means the user selected complete order
            if (parcel == null)
            {
                addingParcel = false;
            }
            else
            {
                order.addParcel(parcel);
                displayParcelAddedMessage(order, remainingCapacity);
                // Stop adding parcels once the drone's remaining capacity is full
                if (order.getParcels().size() >= remainingCapacity)
                {
                    console.display("Drone has reached the remaining capacity. " +
                            "No more parcels can be added...");
                    addingParcel = false;
                }
            }
        }
    }

    /**
     * Calculates the total number of parcels currently
     * waiting in the delivery queue.
     *
     * @return the total number of parcels in the queue
     */
    public int calculateTotalParcelsInQueue() {
        int total = 0;

        for (Order order : orders) {
            total += order.getParcels().size();
        }

        return total;
    }

    /**
     * Prompts the user to confirm whether the order should be added.
     *
     * @return true if the user confirms the order, otherwise false
     */
    public boolean confirmOrder() {
        console.display("Press [yes] to confirm order.");
        console.display("Press [no] to give up.");

        return console.getYesNoInput("Confirm order? ");
    }

    /**
     * Creates an address by prompting the user for
     * street, postcode, city, and state.
     * <p>
     * Each field is validated using the {@link Address} setter methods.
     * If an input is invalid, the user is asked to enter that field again.
     * </p>
     *
     * @return the created address
     */
    public Address createAddress() {
        Address address = new Address();

        // Validate each address field separately
        while (true) {
            try {
                String street = console.getStringInput("Enter street: ");
                address.setStreet(street);
                break;
            } catch (IllegalArgumentException e) {
                console.display(e.getMessage());
                console.display("Please enter again.");
            }
        }

        while (true) {
            try {
                String postcode = console.getStringInput("Enter postcode: ");
                address.setPostcode(postcode);
                break;
            } catch (IllegalArgumentException e) {
                console.display(e.getMessage());
                console.display("Please enter again.");
            }
        }

        while (true) {
            try {
                String city = console.getStringInput("Enter city: ");
                address.setCity(city);
                break;
            } catch (IllegalArgumentException e) {
                console.display(e.getMessage());
                console.display("Please enter again.");
            }
        }

        while (true) {
            try {
                String state = console.getStringInput("Enter state: ");
                address.setState(state);
                break;
            } catch (IllegalArgumentException e) {
                console.display(e.getMessage());
                console.display("Please enter again.");
            }
        }

        return address;
    }

    /**
     * Creates a customer by prompting the user to enter customer details.
     * <p>
     * The name and contact number are validated
     * using the {@link Customer} setter methods.
     * If an input is invalid, the user is asked to enter that field again.
     * The delivery address is created separately
     * using {@link #createAddress()}.
     * </p>
     *
     * @return the created customer
     */
    public Customer createCustomer() {
        Customer customer = new Customer();

        // Validate each customer field separately
        while (true) {
            try {
                String name = console.getStringInput("Enter customer name: ");
                customer.setName(name);
                break;
            } catch (IllegalArgumentException e) {
                console.display(e.getMessage());
                console.display("Please enter again.");
            }
        }

        while (true) {
            try {
                String contact = console.getStringInput
                        ("Enter customer contact number (digits only): ");
                customer.setContact(contact);
                break;
            } catch (IllegalArgumentException e) {
                console.display(e.getMessage());
                console.display("Please enter again.");
            }
        }
        console.display("Delivery Address: ");
        Address address = createAddress();
        customer.setAddress(address);

        return customer;
    }

    /**
     * Creates an order by prompting the user to enter customer and parcel details.
     * <p>
     * This method checks the remaining drone capacity before creating the order.
     * The user can add box or envelope parcels until the order is completed
     * or the remaining capacity is reached.
     * The order is returned only if it contains at
     * least one parcel and is confirmed by the user.
     * </p>
     *
     * @return the created order, or null if the order is dismissed
     */
    public Order createOrder() {
        int remainingCapacity = DRONE_CAPACITY - calculateTotalParcelsInQueue();

        // Stop create order if the current drone queue is already full
        if (remainingCapacity <= 0) {
            console.display("Drone queue is full. " +
                    "Deliver an order before adding a new one.");
            return null;
        }

        console.display("Remaining drone capacity: "
                + remainingCapacity + " parcels");

        Customer customer = createCustomer();
        Order order = new Order(customer);

        // Add parcels to the order until the user completes it or capacity is reached
        addParcelsToOrder(order, remainingCapacity);

        // Do not allow an empty order to be confirmed
        if (order.getParcels().isEmpty()) {
            console.display("Order dismissed because it has no parcels.");
            return null;
        }

        // Let the user check the order before it is added to the queue
        if (confirmOrder()) {
            return order;
        }
        console.display("Order dismissed.");
        return null;
    }

    /**
     * Displays all orders currently waiting in the delivery queue.
     */
    public void displayAllOrders() {
        if (orders.isEmpty()) {
            console.display("No remaining orders.");
            return;
        }
        int orderNumber = 1;
        for (Order order : orders) {
            console.display("----- Order " + orderNumber + " -----");
            console.display(order.toString());
            console.lineBreak();
            orderNumber++;
        }
    }

    /**
     * Displays the box content menu.
     */
    public void displayBoxContent() {
        String menu = """
                Select box content:
                1. Electronics
                2. Liquids
                3. Glassware
                4. Perishables
                5. Clothes
                6. Documents
                7. Complete box
                """;
        console.display(menu);
    }

    /**
     * Displays a message after content has been added to a box.
     * <p>
     * This method shows the remaining number of contents that can still be added
     * to the box.
     * </p>
     *
     * @param box the box that the content was added to
     */
    private void displayContentAddedMessage(Box box)
    {
        console.display("Content added to this box.");

        if (box.getRemainingContentCapacity() > 0)
        {
            console.display("You may add " + box.getRemainingContentCapacity()
                    + " more content(s) or select [7] to complete this box.");
        }

        console.lineBreak();
    }

    /**
     * Delivers and displays the next order in the queue.
     */
    public void displayDeliveredOrder() {
        Order deliveredOrder = handleOrderInQueue();

        if (deliveredOrder == null) {
            console.display("No orders to deliver.");
        } else {
            console.lineBreak();
            console.display("Delivered order:");
            console.display(deliveredOrder.toString());
        }
    }

    /**
     * Displays the envelope feature menu.
     */
    public void displayEnvelopeFeature() {
        String menu = """
                Select envelope feature:
                1. Tamper-evident
                2. Waterproof
                3. Confidential
                4. Standard 
                (If no special feature then select Standard)
                """;
        console.display(menu);
    }

    /**
     * Displays the main menu.
     */
    public void displayMainMenu() {
        console.lineBreak();
        String menu = """
                Drone Logistics Menu:
                1. Assign order
                2. Deliver next order
                3. View delivery queue
                4. Exit
                """;
        console.display(menu);
    }

    /**
     * Displays a message after a parcel has been added to an order.
     * <p>
     * This method shows the current number of parcels in the order and the number
     * of parcels that can still be added.
     * </p>
     *
     * @param order the order that the parcel was added to
     * @param remainingCapacity the remaining parcel capacity in the drone queue
     */
    private void displayParcelAddedMessage(Order order, int remainingCapacity)
    {
        console.display("Parcel added to this order.");
        console.display("Current parcels in this order: " +
                order.getParcels().size());

        // Calculate how many more parcels can still be added to this order
        int remainingParcels = remainingCapacity - order.getParcels().size();

        if (remainingParcels > 0)
        {
            console.display("You may add " + remainingParcels +
                    " more parcel(s) or select [3] to complete the order.");
        }
        console.lineBreak();
    }

    /**
     * Displays the parcel type menu.
     */
    public void displayParcelMenu() {
        String menu = """
                Add parcel to this order.
                Parcel type:
                1. Box
                2. Envelope
                3. Complete order
                """;
        console.display(menu);
    }

    /**
     * Displays the welcome message.
     */
    public void displayWelcomeMessage(){
        console.display("\nWelcome to Drone Logistics System.");
        console.display("Orders are handled using a first come, " +
                "first served queue.");
        console.display("Each drone can carry up to " + DRONE_CAPACITY +
                        " parcels in the current delivery queue.");
    }

    /**
     * Returns the box content that matches the user's menu option.
     *
     * @param option the selected content option
     * @return the matching content, or null if the option does not match a content
     */
    private Content getContentFromOption(int option)
    {
        switch (option)
        {
            case 1:
                return Content.ELECTRONICS;
            case 2:
                return Content.LIQUIDS;
            case 3:
                return Content.GLASSWARE;
            case 4:
                return Content.PERISHABLES;
            case 5:
                return Content.CLOTHES;
            case 6:
                return Content.DOCUMENTS;
            default:
                return null;
        }
    }

    /**
     * Handles the creation of a box parcel.
     * <p>
     * The user can add up to five contents to the box. The box is completed when
     * the user selects the complete option or when the maximum content limit is
     * reached.
     * </p>
     *
     * @return the created box parcel
     */
    public Parcel handleBox() {
        Box box = parcelFactory.createBox();
        boolean addingContent = true;
        console.display("Each box can contain up to "
                + Box.getMaxContents() + " contents.");

        // Continue asking for box contents until the box is completed or becomes full
        while (addingContent)
        {
            displayBoxContent();
            int option = console.getIntInput("Option (1-7): ",
                    "Invalid option.", 1, 7);
            // Option 7 is used to complete the box parcel
            if (option == 7)
            {
                if (box.getContents().isEmpty())
                {
                    console.display("Box must contain at least one content.");
                }
                else
                {
                    addingContent = false;
                }
            }
            else
            {
                // Convert the menu option into a Content enum and add it to the box
                box.addContent(getContentFromOption(option));
                displayContentAddedMessage(box);

                // Stop automatically when the box reaches the maximum content limit
                if (box.getRemainingContentCapacity() == 0)
                {
                    console.display("Box has reached the maximum of "
                            + Box.getMaxContents() + " contents.");
                    console.display("Box completed automatically.\n");
                    addingContent = false;
                }
            }
        }
        return box;
    }

    /**
     * Handles the creation of an envelope parcel using the parcel factory.
     *
     * @return the created envelope parcel
     */
    public Parcel handleEnvelope() {
        displayEnvelopeFeature();
        int option = console.getIntInput("Select feature (1-4): ",
                "Invalid option.", 1, 4);
        // Create an envelope based on the selected feature
        switch (option)
        {
            case 1:
                return parcelFactory.createEnvelope(EnvelopeFeature.TAMPER_EVIDENT);
            case 2:
                return parcelFactory.createEnvelope(EnvelopeFeature.WATERPROOF);
            case 3:
                return parcelFactory.createEnvelope(EnvelopeFeature.CONFIDENTIAL);
            case 4:
                return parcelFactory.createEnvelope(EnvelopeFeature.STANDARD);
        }
        return null;
    }

    /**
     * Removes and returns the next order from the delivery queue.
     *
     * @return the next order, or null if the queue is empty
     */
    public Order handleOrderInQueue() {
        console.lineBreak();
        return orders.poll();
    }

    /**
     * Handles the user's parcel type selection.
     * <p>
     * The user can choose to create a box parcel, create an envelope parcel,
     * or complete the current order. A box or envelope is returned as a
     * {@link Parcel} object.
     * </p>
     *
     * @return the created parcel, or null if the user completes the order
     */
    public Parcel handleParcelType() {
        displayParcelMenu();
        int option = console.getIntInput("Option (1-3): ",
                "Invalid option.", 1, 3);
        switch (option) {
            case 1:
                return handleBox();
            case 2:
                return handleEnvelope();
            case 3:
                // Null is used to show that the user has completed the order
                return null;
        }
        return null;
    }

    /**
     * Runs the main system loop.
     * <p>
     * The user can assign orders,
     * deliver the next order, view the delivery queue,
     * or exit the system.
     * </p>
     */
    public void handleSystem() {
        int option;
        displayWelcomeMessage();
        do{
            displayMainMenu();
            option = console.getIntInput("Select action (1-4): ",
                    "Invalid option.",1,4);
            switch (option)
            {
                case 1:
                    addOrderToQueue();
                    break;
                case 2:
                    displayDeliveredOrder();
                    break;
                case 3:
                    displayAllOrders();
                    break;
                case 4:
                    console.display("Exiting...");
                    break;
            }

        } while (option != 4);
    }
}

