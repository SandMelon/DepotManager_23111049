package view;

import controller.DepotController;

import javax.swing.*;
import java.awt.*;

/**
 * The main application window. Implements DepotController.DepotListener
 * (the Observer role) so that it is notified, and refreshes its child
 * panels, every time the model changes.
 */
public class DepotManagerFrame extends JFrame implements DepotController.DepotListener {

    private static final long serialVersionUID = 1L;

    private DepotController controller;
    private final ParcelListPanel parcelListPanel = new ParcelListPanel();
    private final CustomerQueuePanel customerQueuePanel = new CustomerQueuePanel();
    private final ProcessingPanel processingPanel = new ProcessingPanel();

    /**
     * Creates the main window: registers itself with the controller as a
     * DepotListener, lays out the parcel list, customer queue, processing and
     * control panels, and displays the initial state of the model.
     *
     * @param controller the application's controller
     */
    public DepotManagerFrame(DepotController controller) {
        this.controller = controller;

        setTitle("Depot Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(800, 550));

        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JSplitPane listsPanel = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                parcelListPanel,
                customerQueuePanel);

        listsPanel.setResizeWeight(0.6);

        ControlPanel controlPanel = new ControlPanel(controller, processingPanel);

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.add(processingPanel, BorderLayout.CENTER);
        bottomPanel.add(controlPanel, BorderLayout.SOUTH);

        contentPanel.add(listsPanel, BorderLayout.CENTER);
        contentPanel.add(bottomPanel, BorderLayout.SOUTH);

        setContentPane(contentPanel);
        setSize(1150, 750);
        setLocationRelativeTo(null);

        controller.addListener(this);
        onDepotUpdated();
    }

    /**
     * Called by the controller whenever the model changes: refreshes the
     * parcel list and customer queue panels from the controller's model.
     */
    @Override
    public void onDepotUpdated() {
        parcelListPanel.refresh(controller.getParcelMap());
        customerQueuePanel.refresh(controller.getCustomerQueue());
    }
}