import java.util.Scanner;

/**
 * The {@code ConsoleIO} class provides a simple interface for handling
 * console-based input and output operations.
 * <p>
 * It wraps a {@link Scanner} object to read user input and provides utility
 * methods for displaying prompts and retrieving user responses as strings or
 * integers.
 * </p>
 *
 * @author FIT 1051 Admin , Sherine Lau
 * @version <p>1.0 - created the basic scaffold for the ConsoleIO class</p>
 * <p>1.1 - added ranged integer input validation</p>
 * <p>1.2 - added yes/no input validation</p>
 */
public class ConsoleIO
{

    private final Scanner INPUT;


    /**
     * Default constructor that initializes the scanner to read from standard
     * input ({@code System.in}).
     */
    public ConsoleIO()
    {
        INPUT = new Scanner(System.in);
    }

    /**
     * Constructs a {@code ConsoleIO} object using a provided {@link Scanner}
     * instance.
     *
     * @param console the scanner to use for input
     */
    public ConsoleIO(Scanner console)
    {
        INPUT = console;
    }

    /**
     * Closes the underlying scanner.
     * <p>
     * Once closed, no further input can be read using this object.
     * </p>
     */
    public void close()
    {
        INPUT.close();
    }

    /**
     * Displays a message to the console.
     *
     * @param prompt the message to display
     */
    public void display(String prompt)
    {
        System.out.println(prompt);
    }

    /**
     * Prompts the user for input and attempts to parse the response as an
     * integer.
     *
     * @param prompt the message displayed to the user
     * @return the integer value entered by the user
     * @throws NumberFormatException if the input cannot be parsed as an
     *                               integer
     */
    public int getIntInput(String prompt) throws NumberFormatException
    {
        return Integer.parseInt(getStringInput(prompt).trim());
    }

    /**
     * Prompts the user for an integer input within a specified range.
     *
     * @param prompt       the message displayed to the user
     * @param errorMessage the message displayed if input is invalid
     * @param min          the minimum acceptable value
     * @param max          the maximum acceptable value
     * @return the validated integer input, or -1 if invalid
     */
    public int getIntInput(String prompt, String errorMessage, int min, int max)
    {
        int input = -1;

        do {
            try {
                input = getIntInput(prompt);

                if (input < min || input > max) {
                    throw new IllegalArgumentException();
                }
            } catch (NumberFormatException nfe) {
                display(errorMessage + " Please enter again.");
            } catch (IllegalArgumentException ie) {
                display("Please enter a number between " + min + " and " + max + ".");
            }

        } while (input < min || input > max);

        return input;
    }


    /**
     * Prompts the user for input and returns the entered value as a string.
     *
     * @param prompt the message displayed to the user
     * @return the user's input as a string
     */
    public String getStringInput(String prompt)
    {
        display(prompt);
        return INPUT.nextLine();
    }

    /**
     * Prompts the user to enter yes or no and repeats until a valid input is given.
     *
     * @param prompt the message displayed to the user
     * @return true if the user enters yes, false if the user enters no
     */
    public boolean getYesNoInput(String prompt)
    {
        while (true) {
            String input = getStringInput(prompt).trim();

            if (input.equalsIgnoreCase("yes"))
            {
                return true;
            } else if (input.equalsIgnoreCase("no"))
            {
                return false;
            } else
            {
                display("Please enter yes or no.");
            }
        }
    }

    /**
     * Prints a blank line to the console.
     * <p>
     * This method is used to improve readability of console output by inserting
     * spacing between sections of text.
     * </p>
     */
    public void lineBreak()
    {
        System.out.println();
    }
}
