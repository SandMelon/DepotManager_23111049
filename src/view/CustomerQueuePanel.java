package view;

import model.Customer;
import model.CustomerQueue;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/** Displays the current queue of customers waiting to be served. */
public class CustomerQueuePanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> queueList = new JList<>(listModel);

    /**
     * Creates the panel that lists the customers waiting in the queue.
     */
    public CustomerQueuePanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Customer Queue"));

        queueList.setFixedCellHeight(28);

        add(new JScrollPane(queueList), BorderLayout.CENTER);
    }

    /**
     * Redisplays the queue so that it matches the current contents of the
     * given CustomerQueue, in queue order.
     *
     * @param customerQueue the queue to display
     */
    public void refresh(CustomerQueue customerQueue) {
        listModel.clear();

        List<Customer> customers = customerQueue.getQueueSnapshot();

        for (Customer customer : customers) {
            listModel.addElement(customer.getSequenceNumber()
                    + " | " + customer.getName()
                    + " | Parcel: " + customer.getParcelId());
        }
    }
}