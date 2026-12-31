package app;

import controller.DepotController;
import model.CustomerQueue;
import model.ParcelMap;
import model.Worker;
import model.InvalidParcelDataException;
import view.DepotManagerFrame;

import javax.swing.*;
import java.io.IOException;

/** Application entry point: wires up the model, controller and view. */
public class DepotManagerApp {

    /**
     * Application entry point. Creates the model objects (a ParcelMap, a
     * CustomerQueue and a Worker), creates a DepotController around them, loads
     * the initial data from data/parcels.txt and data/customers.txt (printing a
     * warning to System.err if either file cannot be loaded), and then creates
     * and shows a DepotManagerFrame.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        ParcelMap parcelMap = new ParcelMap();
        CustomerQueue customerQueue = new CustomerQueue();
        Worker worker = new Worker("Depot Worker");

        DepotController controller = new DepotController(
                parcelMap, customerQueue, worker);

        try {
            controller.loadParcelsFromFile("data/parcels.txt");
        } catch (IOException | InvalidParcelDataException e) {
            System.err.println("Warning: Unable to load parcels: " + e.getMessage());
        }

        try {
            controller.loadCustomersFromFile("data/customers.txt");
        } catch (IOException e) {
            System.err.println("Warning: Unable to load customers: " + e.getMessage());
        }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                DepotManagerFrame frame = new DepotManagerFrame(controller);
                frame.setVisible(true);
            }
        });
    }
}