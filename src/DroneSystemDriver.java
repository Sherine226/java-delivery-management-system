/**
 * The main driving class for the Drone logistics system.
 *
 * @author Sherine Lau
 * @version 1.0 - created the driver class
 */

public class DroneSystemDriver
{
    /**
     * Main method, this is where execution starts
     *
     * @param args command line arguments
     */
    public static void main(String[] args)
    {
        // creating an object of the DroneSystemManage class so that we can
        // call the handleSystem method
        DroneSystemManage system = new DroneSystemManage();
        // calling the handleSystem method
        system.handleSystem();

    }

}
