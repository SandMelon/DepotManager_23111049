package view;

import model.ProcessingResult;

import javax.swing.*;
import java.awt.*;
import java.util.Locale;

/** Displays details of the parcel most recently processed by the worker. */
public class ProcessingPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final JTextArea detailsArea = new JTextArea(6, 24);

    /**
     * Creates the panel that shows the outcome of the most recent
     * processing of a customer.
     */
    public ProcessingPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Current Processing"));

        detailsArea.setEditable(false);
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);
        detailsArea.setFont(new Font("SansSerif", Font.PLAIN, 14));
        detailsArea.setMargin(new Insets(10, 10, 10, 10));

        add(new JScrollPane(detailsArea), BorderLayout.CENTER);
    }

    /**
     * Shows the given result: for a successful result, the customer's name,
     * the parcel ID and the fee; for a failed result, the failure message.
     * A null result clears the display.
     *
     * @param result the result to show (may be null)
     */
    public void showResult(ProcessingResult result) {
        if (result == null) {
            detailsArea.setText("");
        } else if (result.isSuccess()) {
            detailsArea.setText(
                    "Customer: " + result.getCustomer().getName()
                    + "\nParcel ID: " + result.getParcel().getId()
                    + "\nCollection Fee: "
                    + String.format(Locale.UK, "£%.2f", result.getFee())
                    + "\nStatus: Successfully collected");
        } else {
            detailsArea.setText(result.getMessage());
        }
    }
}