/**
 * The {@code Address} class represents the delivery address of an order
 * in Malaysia.
 * <p>
 * An address contains a street, postcode, city, and state.
 * </p>
 * <p>
 * The address has the following rules:
 * <ul>
 *   <li>Street must be between 2 and 30 characters.</li>
 *   <li>Postcode must contain exactly 5 digits.</li>
 *   <li>City and state must be between 2 and 20 characters.</li>
 *   <li>City must contain letters and spaces only.</li>
 *   <li>State must contain letters and spaces only.</li>
 *   <li>Null values cannot be added.</li>
 * </ul>
 * </p>
 *
 * @author Sherine Lau
 * @version 1.0 - created the Address class with validation
 */

public class Address {
    private String street;
    private String postcode;
    private String city;
    private String state;

    /**
     * Default constructor that sets the address to unknown
     */
    public Address() {
        this.street="unknown";
        this.postcode="unknown";
        this.city="unknown";
        this.state="unknown";
    }

    /**
     * Parameterized constructor that initializes the address
     * @param street the street of address
     * @param postcode the postcode of address
     * @param city the city of address
     * @param state the state of address
     */
    public Address(String street,String postcode,String city,String state) {
        setStreet(street);
        setPostcode(postcode);
        setCity(city);
        setState(state);
    }

    /**
     * Accessor method for city of the address
     *
     * @return the city of the address
     */
    public String getCity() {
        return city;
    }

    /**
     * Accessor method for postcode of the address
     *
     * @return postcode of the address
     */
    public String getPostcode() {
        return postcode;
    }

    /**
     * Accessor method for state of the address
     *
     * @return state of the address
     */
    public String getState() {
        return state;
    }

    /**
     * Accessor method for street of the address
     *
     * @return street of the address
     */
    public String getStreet() {
        return street;
    }

    /**
     * A basic mutator method for city of the address.
     *
     * @param city new city for the address
     * @throws IllegalArgumentException if city name is null,
     *                                  not between 2 and 20 characters,
     *                                  or contain characters other than letters and spaces
     */
    public void setCity(String city) {
        if(city == null || city.trim().length() < 2 || city.trim().length() > 20){
            throw new IllegalArgumentException
                    ("City name must be between 2 and 20 characters. ");
        }
        city = city.trim();

        for (int i = 0; i < city.length(); i++) {
            char current = city.charAt(i);
            // Only letters and spaces are allowed.
            if (!Character.isLetter(current) && current != ' ') {
                throw new IllegalArgumentException
                        ("City name must contain letters and spaces only.");
            }
        }

        this.city = city;
    }

    /**
     * A basic mutator method for postcode of the address.
     *
     * @param postcode new postcode for the address
     * @throws IllegalArgumentException if postcode is null, not 5 digit,
     *                                  or contain non-digit
     */
    public void setPostcode(String postcode) {
        if(postcode == null || postcode.trim().length() != 5){
            throw new IllegalArgumentException
                    ("Postcode must contain exactly 5 digits. ");
        }

        postcode = postcode.trim();

        for (int i = 0; i < postcode.length(); i++) {
            // Only digits are allowed.
            if (!Character.isDigit(postcode.charAt(i))) {
                throw new IllegalArgumentException
                        ("Postcode must contain exactly 5 digits. ");
            }
        }
        this.postcode = postcode;
    }

    /**
     * A basic mutator method for state of the address.
     *
     * @param state new state for the address
     * @throws IllegalArgumentException if state is null,
     *                                  not between 2 and 20 characters
     *                                  or contains characters other than letters and spaces
     */
    public void setState(String state) {
        if (state == null || state.trim().length() < 2 || state.trim().length() > 20)
        {
            throw new IllegalArgumentException
                    ("State name must be between 2 and 20 characters.");
        }

        state = state.trim();

        for (int i = 0; i < state.length(); i++) {
            char current = state.charAt(i);
            // Only letters and spaces are allowed.
            if (!Character.isLetter(current) && current != ' ')
            {
                throw new IllegalArgumentException
                        ("State name must contain letters and spaces only.");
            }
        }

        this.state = state;
    }

    /**
     * A basic mutator method for the street of the address.
     *
     * @param street the new street for the address
     * @throws IllegalArgumentException if street is null,
     *                                  not between 2 and 30 characters
     */
    public void setStreet(String street) {
        if(street == null || street.trim().length() < 2
                || street.trim().length() > 30){
            throw new IllegalArgumentException
                    ("Street name must be between 2 and 30 characters.");
        }

        this.street = street.trim();
    }

    /**
     * Returns a string representation of the address.
     *
     * @return a formatted string describing the address
     */
    @Override
    public String toString(){
        return street + ", " + postcode + ", " + city + ", " + state;
    }
}
