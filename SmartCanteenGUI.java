import javax.swing.*;
import java.awt.*;

public class SmartCanteenGUI extends JFrame {

    private JTextField nameField;
    private JComboBox<String> foodBox;
    private JSpinner quantitySpinner;
    private JTextArea orderArea;
    private JLabel tokenLabel;
    private JLabel statusLabel;

    private Canteen canteen = new Canteen();
    private Order currentOrder;

    private FoodItem[] menu = {
        new Food(1, "Burger", 80),
        new Food(2, "Pizza", 120),
        new Food(3, "Sandwich", 60),
        new Food(4, "French Fries", 50),
        new Beverage(5, "Coffee", 30),
        new Beverage(6, "Cold Drink", 40)
    };

    public SmartCanteenGUI() {

        setTitle("Smart Canteen Token System");
        setSize(700, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createGUI();
    }

    private void createGUI() {

        setLayout(new BorderLayout(10, 10));

        // ---------- TOP PANEL ----------

        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 8, 8));

        inputPanel.setBorder(
            BorderFactory.createTitledBorder("Place Order")
        );

        inputPanel.add(new JLabel("Student Name:"));

        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Food Item:"));

        String[] foodNames = {
            "Burger - ₹80",
            "Pizza - ₹120",
            "Sandwich - ₹60",
            "French Fries - ₹50",
            "Coffee - ₹30",
            "Cold Drink - ₹40"
        };

        foodBox = new JComboBox<>(foodNames);
        inputPanel.add(foodBox);

        inputPanel.add(new JLabel("Quantity:"));

        quantitySpinner =
            new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));

        inputPanel.add(quantitySpinner);

        add(inputPanel, BorderLayout.NORTH);


        // ---------- CENTER PANEL ----------

        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));

        orderArea = new JTextArea();
        orderArea.setEditable(false);
        orderArea.setFont(new Font("Arial", Font.PLAIN, 14));

        centerPanel.add(
            new JScrollPane(orderArea),
            BorderLayout.CENTER
        );

        add(centerPanel, BorderLayout.CENTER);


        // ---------- STATUS PANEL ----------

        JPanel statusPanel = new JPanel(new GridLayout(2, 2));

        tokenLabel = new JLabel("Current Token: ---");
        statusLabel = new JLabel("Status: No Active Order");

        statusPanel.add(tokenLabel);
        statusPanel.add(statusLabel);

        add(statusPanel, BorderLayout.WEST);


        // ---------- BUTTON PANEL ----------

        JPanel buttonPanel = new JPanel();

        JButton addButton = new JButton("Add Item");
        JButton placeButton = new JButton("Place Order");
        JButton processButton = new JButton("Process Next");
        JButton readyButton = new JButton("Mark Ready");
        JButton collectButton = new JButton("Collect");

        buttonPanel.add(addButton);
        buttonPanel.add(placeButton);
        buttonPanel.add(processButton);
        buttonPanel.add(readyButton);
        buttonPanel.add(collectButton);

        add(buttonPanel, BorderLayout.SOUTH);


        // ---------- BUTTON ACTIONS ----------

        addButton.addActionListener(e -> addItem());

        placeButton.addActionListener(e -> placeOrder());

        processButton.addActionListener(e -> processNext());

        readyButton.addActionListener(e -> changeStatus("Ready"));

        collectButton.addActionListener(e -> collectOrder());
    }


    // ---------- ADD ITEM ----------

    private void addItem() {

        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter student name."
            );
            return;
        }

        if (currentOrder == null) {

            int token = canteen.generateToken();

            currentOrder = new Order(token, name);

            tokenLabel.setText(
                "Current Token: " + token
            );
        }

        int index = foodBox.getSelectedIndex();

        int quantity =
            (Integer) quantitySpinner.getValue();

        currentOrder.addItem(menu[index], quantity);

        orderArea.append(
            menu[index].getName()
            + " x "
            + quantity
            + " added\n"
        );
    }


    // ---------- PLACE ORDER ----------

    private void placeOrder() {

        if (currentOrder == null ||
            currentOrder.getItems().isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please add an item first."
            );

            return;
        }

        canteen.addOrder(currentOrder);

        orderArea.append(
            "\nOrder Placed Successfully!"
            + "\nToken: "
            + currentOrder.getToken()
            + "\nCustomer: "
            + currentOrder.getCustomerName()
            + "\nTotal: ₹"
            + currentOrder.calculateBill()
            + "\nStatus: Pending\n"
        );

        statusLabel.setText("Status: Pending");

        JOptionPane.showMessageDialog(
            this,
            "Order placed!\nYour token is "
            + currentOrder.getToken()
        );

        currentOrder = null;

        nameField.setText("");
    }


    // ---------- PROCESS NEXT ORDER ----------

    private void processNext() {

        Order order = canteen.getCurrentOrder();

        if (order == null) {

            JOptionPane.showMessageDialog(
                this,
                "No orders in the queue."
            );

            return;
        }

        order.setStatus("Preparing");

        tokenLabel.setText(
            "Current Token: "
            + order.getToken()
        );

        statusLabel.setText(
            "Status: Preparing"
        );

        orderArea.append(
            "\nToken "
            + order.getToken()
            + " is now being prepared.\n"
        );
    }


    // ---------- MARK READY ----------

    private void changeStatus(String status) {

        Order order = canteen.getCurrentOrder();

        if (order == null) {

            JOptionPane.showMessageDialog(
                this,
                "No order is being processed."
            );

            return;
        }

        if (!order.getStatus().equals("Preparing")) {

            JOptionPane.showMessageDialog(
                this,
                "Order must be in Preparing status first."
            );

            return;
        }

        order.setStatus(status);

        statusLabel.setText(
            "Status: " + status
        );

        orderArea.append(
            "Token "
            + order.getToken()
            + " is Ready.\n"
        );
    }


    // ---------- COLLECT ORDER ----------

    private void collectOrder() {

        Order order = canteen.getCurrentOrder();

        if (order == null) {

            JOptionPane.showMessageDialog(
                this,
                "No order is available."
            );

            return;
        }

        if (!order.getStatus().equals("Ready")) {

            JOptionPane.showMessageDialog(
                this,
                "Order is not ready yet."
            );

            return;
        }

        order.setStatus("Collected");

        orderArea.append(
            "Token "
            + order.getToken()
            + " collected.\n"
        );

        canteen.removeCurrentOrder();

        tokenLabel.setText("Current Token: ---");
        statusLabel.setText("Status: No Active Order");
    }


    // ---------- MAIN METHOD ----------

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            SmartCanteenGUI app =
                new SmartCanteenGUI();

            app.setVisible(true);
        });
    }
}