import java.util.ArrayList;
/**
 * The {@code Box} class represents a box parcel
 * in the drone logistics system.
 * <p>
 * A box contains a list of {@link Content} items.
 * These contents are used to calculate the total parcel cost
 * and determine the flight category of the box.
 * </p>
 *
 * <p>
 * The box has the following rules:
 * <ul>
 *   <li>It must contain at least one content item.</li>
 *   <li>It can contain up to {@code MAX_CONTENTS} contents.</li>
 *   <li>Null contents cannot be added.</li>
 * </ul>
 * </p>
 *
 * @author Sherine Lau
 * @version 1.0 - created the Box class with content storage,
 * cost calculation, and flight category update
 */

public class Box extends Parcel {
    private ArrayList<Content> contents;
    private static final int MAX_CONTENTS = 5;

    /**
     * Default constructor that creates an empty box parcel.
     * <p>
     * The box starts with an empty content list and a standard flight category.
     * </p>
     */
    public Box() {
        super();
        this.contents = new ArrayList<Content>();
    }

    /**
     * Constructs a box parcel with a given list of contents.
     *
     * @param contents the list of contents stored in the box
     */
    public Box(ArrayList<Content> contents) {
        super();
        setContents(contents);
    }

    /**
     * Adds a content item to the box.
     * <p>
     * After the content is added, the box's flight category is updated based on
     * the highest priority content in the box.
     * </p>
     *
     * @param content the content item to add
     * @throws IllegalArgumentException if the content is null or the box is full
     */
    public void addContent(Content content) {
        if (content == null) {
            throw new IllegalArgumentException("Content cannot be null");
        }
        if (contents.size() >= MAX_CONTENTS) {
            throw new IllegalArgumentException("Box cannot contain more than 5 contents.");
        }
        contents.add(content);
        // Update the box category after a new content is added
        updateCategory();
    }

    /**
     * Calculates the total cost of the box.
     * <p>
     * The total cost is calculated by adding the base parcel cost to the cost of
     * each content item in the box.
     * </p>
     *
     * @return the total cost of the box
     */
    @Override
    public double calculateCost() {
        double total = getBaseCost();
        for (int i = 0; i < contents.size(); i++){
            total += contents.get(i).getCost();
        }
        return total;
    }

    /**
     * Returns a copy of the contents stored in the box.
     *
     * @return a copy of the content list
     */
    public ArrayList<Content> getContents() {
        return new ArrayList<Content>(contents);
    }

    /**
     * Returns the maximum number of contents allowed in a box.
     *
     * @return the maximum number of contents
     */
    public static int getMaxContents()
    {
        return MAX_CONTENTS;
    }

    /**
     * Returns the number of contents that can still be added to the box.
     *
     * @return the remaining content capacity
     */
    public int getRemainingContentCapacity() {
        return MAX_CONTENTS - contents.size();
    }

    /**
     * Sets the contents of the box.
     * <p>
     * The box's flight category is updated after the contents are set.
     * </p>
     *
     * @param contents the new list of contents
     * @throws IllegalArgumentException if the list is null, empty,
     *                                  or contains more than the maximum allowed contents
     */
    public void setContents(ArrayList<Content> contents) {
        if (contents == null || contents.isEmpty()) {
            throw new IllegalArgumentException
                    ("Box must contain at least one item");
        }
        if (contents.size() > MAX_CONTENTS) {
            throw new IllegalArgumentException
                    ("Box cannot contain more than 5 contents.");
        }

        this.contents = new ArrayList<Content>(contents);
        updateCategory();
    }

    /**
     * Returns a string representation of the box.
     * <p>
     * Includes the box contents, flight category, base cost, and parcel cost.
     * </p>
     *
     * @return a formatted string describing the box
     */
    @Override
    public String toString() {
        return "\nBox"
                + "\nBox Contents: " + contents
                + "\n" + super.toString()
                + "\nParcel Cost: $" + calculateCost();
    }

    /**
     * Updates the flight category of the box.
     * <p>
     * The category is determined by checking the priority of each content item.
     * If the box contains hazardous content, it becomes hazardous. If it contains
     * no hazardous content but contains fragile content, it becomes fragile.
     * Otherwise, it remains standard.
     * </p>
     */
    private void updateCategory() {
        category = FlightCategory.STANDARD;
        // Find the highest risk category using the lowest priority number
        for (int i = 0; i < contents.size(); i++)
        {
            if (contents.get(i).getCategory().getPriority() < category.getPriority())
            {
                category = contents.get(i).getCategory();
            }
        }
    }

}
