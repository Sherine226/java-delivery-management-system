/**
 * The {@code Customer} class represents a customer
 * in the drone logistics system.
 * <p>
 * A customer contains a name, contact number, and delivery address.
 * </p>
 * <p>
 * The customer has the following rules:
 * <ul>
 *   <li>Name must be between 2 and 30 characters.</li>
 *   <li>Name must contain letters and spaces only.</li>
 *   <li>Contact number must contain 10 to 12 digits.</li>
 *   <li>Address cannot be null.</li>
 * </ul>
 * </p>
 *
 * @author Sherine Lau
 * @version 1.0 - created the Customer class with validation
 */
public class Customer {
    private String name;
    private String contact;
    private Address address;

    /**
     * Default constructor that sets the customer details to default values.
     */
    public Customer() {
        this.name="unknown";
        this.contact="unknown";
        this.address = null;
    }

    /**
     * Parameterized constructor that initializes the customer details.
     *
     * @param name the name of the customer
     * @param contact the contact number of the customer
     * @param address the delivery address of the customer
     */
    public Customer(String name,String contact,Address address)
    {
        setName(name);
        setContact(contact);
        setAddress(address);
    }

    /**
     * Accessor method for the delivery address of the customer.
     *
     * @return the delivery address
     */
    public Address getAddress() {
        return address;
    }

    /**
     * Accessor method for the contact number of the customer.
     *
     * @return the contact number
     */
    public String getContact() {
        return contact;
    }

    /**
     * Accessor method for the name of the customer.
     *
     * @return the customer name
     */
    public String getName() {
        return name;
    }

    /**
     * A basic mutator method for the delivery address of the customer.
     *
     * @param address the new delivery address
     * @throws IllegalArgumentException if address is null
     */
    public void setAddress(Address address) {
        if (address == null) {
            throw new IllegalArgumentException("Address cannot be null");
        }
        this.address = address;
    }

    /**
     * A basic mutator method for the contact number of the customer.
     *
     * @param contact the new contact number
     * @throws IllegalArgumentException if contact is null, not 10 to 12 digits
     *                                  or contains non-digit characters
     */
    public void setContact(String contact) {
        if(contact == null || contact.trim().length() < 10
                || contact.trim().length() > 12){
            throw new IllegalArgumentException
                    ("Contact number must be 10 to 12 digits.");
        }
        contact = contact.trim();

        for (int i = 0; i < contact.length(); i++)
        {
            // Only digits are allowed.
            if (!Character.isDigit(contact.charAt(i)))
            {
                throw new IllegalArgumentException
                        ("Contact number must contain digits only.");
            }
        }
        this.contact = contact;
    }

    /**
     * A basic mutator method for the name of the customer.
     *
     * @param name the new customer name
     * @throws IllegalArgumentException if name is null,
     *                                  not between 2 and 30 characters,
     *                                  or contains characters other than letters and spaces
     */
    public void setName(String name) {
        if(name == null || name.trim().length() < 2
                || name.trim().length() > 30){
            throw new IllegalArgumentException
                    ("Name must be between 2 and 30 characters.");
        }
        name = name.trim();

        for (int i = 0; i < name.length(); i++) {
            char current = name.charAt(i);
            // Only letters and spaces are allowed.
            if (!Character.isLetter(current) && current != ' ') {
                throw new IllegalArgumentException
                        ("Name must contain letters and spaces only.");
            }
        }

        this.name = name;
    }

    /**
     * Returns a string representation of the customer.
     *
     * @return a formatted string describing the customer
     */
    @Override
    public String toString(){
        return "Customer Name: " + name
                + "\nContact Number: " + contact
                + "\nDelivery Address: " + address;
    }
}
