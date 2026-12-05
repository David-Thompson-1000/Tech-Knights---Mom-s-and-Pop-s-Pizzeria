import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;
import java.awt.*;


// CHECKOUT PAGE
class CheckoutPage extends JFrame {

    private final Order order;
    private Customer customer;
    private final CardLayout cards = new CardLayout();
    private final JPanel pageHost = new JPanel(cards);

    private JFrame menuScreen;

    private final JTextField phoneField = new JTextField();
    private final JLabel accountStatus = new JLabel(" ");
    private final JPanel accountInfo = new JPanel();
    private final JLabel selectedCustomer = new JLabel("No customer selected");
    private final JComboBox<String> payment = new JComboBox<>(new String[]{"Cash", "Card"});
    private final JPanel cardFields = new JPanel(new GridLayout(0, 2, 8, 8));

    private final JTextField cardNumber = new JTextField();
    private final JTextField expiry = new JTextField();
    private final JTextField cvv = new JTextField();
    private final JTextField zip = new JTextField();
    private final JTextField signature = new JTextField();

    private final CustomerPage customerPage;
    private final ReceiptPage receiptPage = new ReceiptPage();

    private final JButton cart = new JButton("Cart");
    private final JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));

    //Build the whole page view of the checkout page.
    public CheckoutPage(Order order, JFrame menuScreen) {
        if (order == null) throw new IllegalArgumentException("Order cannot be null.");
        this.order = order;
        this.menuScreen = menuScreen;
        customerPage = new CustomerPage(this);

        setTitle("Mom and Pop's Pizzeria - Checkout");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 700);
        setMinimumSize(new Dimension(900, 650));
        setLocationRelativeTo(null);

        pageHost.add(buildCheckout(), "checkout");
        pageHost.add(customerPage, "customer");
        pageHost.add(receiptPage, "receipt");

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Color.WHITE);
        root.add(pageHost, BorderLayout.CENTER);
        root.add(footer(), BorderLayout.SOUTH);
        setContentPane(root);

        backToMenu();
    }

    //launches the entire checkout page.
    public static void launch(Order order, JFrame menuScreen) {
        SwingUtilities.invokeLater(() -> new CheckoutPage(order, menuScreen).setVisible(true));
    }
    //takes the checkout column on the right side and the order column on the left side
    //and puts them together.
    private JPanel buildCheckout() {
        JPanel whole = new JPanel(new GridLayout(1, 2));
        whole.setBackground(Color.WHITE);
        whole.add(orderColumn());
        whole.add(customerColumn());
        return whole;
    }

    //sets up the order view on the left side of the checkout page
    //and lets employee view what items customer has and checks them out.
    private JPanel orderColumn() {
        JPanel left = new JPanel(new BorderLayout());
        left.setBackground(Color.WHITE);
        left.setBorder(new MatteBorder(0, 0, 0, 2, new Color(220,220,220)));

        JLabel heading = new JLabel("Order: " + String.format("#%02d", order.order_id));
        heading.setFont(new Font("Arial", Font.PLAIN, 18));
        heading.setBorder(new CompoundBorder(new MatteBorder(0,0,2,0,new Color(220,220,220)),
                new EmptyBorder(18,22,14,10)));
        left.add(heading, BorderLayout.NORTH);

        JPanel items = new JPanel();
        items.setBackground(Color.WHITE);
        items.setLayout(new BoxLayout(items, BoxLayout.Y_AXIS));
        items.setBorder(new EmptyBorder(25,25,10,12));
        if (order.items != null) for (Object obj : order.items) {
            if (obj instanceof Menu_Item) {
                Menu_Item item = (Menu_Item)obj;
                JLabel row = new JLabel("1   " + item.menu_item_name + "                         " + money(item.price));
                row.setFont(new Font("Arial", Font.PLAIN, 17));
                items.add(row);
                items.add(Box.createVerticalStrut(14));
            }
        }
        left.add(items, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout(8,25));
        bottom.setBackground(Color.WHITE);
        bottom.setBorder(new EmptyBorder(12,24,20,12));
        JLabel totalLabel = new JLabel("Total Amount Due:");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 17));
        JLabel total = new JLabel(money(order.total_cost()));
        total.setFont(new Font("Arial", Font.PLAIN, 17));
        JPanel totalRow = new JPanel(new BorderLayout());
        totalRow.setBackground(Color.WHITE);
        totalRow.add(totalLabel, BorderLayout.WEST);
        totalRow.add(total, BorderLayout.EAST);

        JButton place = new JButton("Place Order");
        style(place, new Color(81,105,248), Color.WHITE);
        place.setPreferredSize(new Dimension(0,68));
        place.addActionListener(e -> completePayment());
        bottom.add(totalRow, BorderLayout.NORTH);
        bottom.add(place, BorderLayout.SOUTH);
        left.add(bottom, BorderLayout.SOUTH);
        return left;
    }
    //sets the customers side seen to the right of the checkout where
    //employee searches, enters and pull up customers info.
    private JPanel customerColumn() {
        setLayout(null);
        JPanel right = new JPanel();
        right.setBackground(Color.WHITE);
        right.setBorder(new EmptyBorder(20,18,18,18));
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));

        JPanel searchRow = new JPanel(new BorderLayout(7,7));
        searchRow.setBackground(Color.WHITE);
        phoneField.setFont(new Font("Arial", Font.PLAIN, 17));
        phoneField.setBorder(new CompoundBorder(new LineBorder(Color.BLACK,2,true), new EmptyBorder(9,9,9,9)));
        JButton search = new JButton("Search");
        style(search, Color.WHITE, Color.BLACK);
        search.addActionListener(e -> lookupCustomer());
        searchRow.add(phoneField, BorderLayout.CENTER);
        searchRow.add(search, BorderLayout.EAST);

        accountStatus.setFont(new Font("Arial", Font.PLAIN, 22));
        accountInfo.setBackground(Color.WHITE);
        accountInfo.setLayout(new BoxLayout(accountInfo, BoxLayout.Y_AXIS));

        JButton manual = link("Enter customer Information manually?");
        manual.setLayout(null);
        manual.setBounds(500,500,100,100);
        manual.addActionListener(e -> {
            customerPage.clearForm();
            showPage("customer");
        });

        selectedCustomer.setFont(new Font("Arial", Font.BOLD, 17));
        JPanel typeRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        typeRow.setBackground(Color.WHITE);
        JLabel type = new JLabel("Transaction Type:");
        type.setFont(new Font("Arial", Font.BOLD, 17));
        payment.setFont(new Font("Arial", Font.PLAIN, 17));
        typeRow.add(type);
        typeRow.add(payment);

        addCardField("Debit/Credit Card Number:", cardNumber);
        addCardField("Month/Year:", expiry);
        addCardField("CVV:", cvv);
        addCardField("Billing Zip Code:", zip);
        addCardField("Signature:", signature);
        payment.addActionListener(e -> updateCardVisibility());
        updateCardVisibility();

        right.add(searchRow);
        right.add(Box.createVerticalStrut(20));
        right.add(accountStatus);
        right.add(Box.createVerticalStrut(10));
        right.add(accountInfo);
        right.add(Box.createVerticalStrut(12));
        right.add(manual);
        right.add(Box.createVerticalStrut(15));
        right.add(selectedCustomer);
        right.add(typeRow);
        right.add(cardFields);
        return right;
    }
    //adds a field where employee can enter customers card information.
    private void addCardField(String label, JTextField field) {
        JLabel caption = new JLabel(label);
        caption.setFont(new Font("Arial", Font.BOLD, 15));
        field.setFont(new Font("Arial", Font.PLAIN, 16));
        cardFields.add(caption);
        cardFields.add(field);
    }

    //if customer pays with card, the card fields will show.
    private void updateCardVisibility() {
        boolean card = "Card".equalsIgnoreCase((String)payment.getSelectedItem());
        cardFields.setVisible(card);
        if (!card) {
            cardFields.setVisible(false);
        }
        revalidate(); repaint();
    }
    //takes employee from in the checkout page and back to menu page with their items saved
    public void backToMenu(){
        top.setBorder(new EmptyBorder(0, 370, 0, 0));
        top.add(cart);

        add(top, BorderLayout.NORTH);

        cart.addActionListener(e -> {
            menuScreen.setVisible(true);
            dispose();

        });
    }

    //goes through every customer stored in the system to see if the phone number that was entered matches any of their accounts.
    private void lookupCustomer() {
        String digits = phoneField.getText().replaceAll("\\D", "");
        if (digits.isBlank()) {
            JOptionPane.showMessageDialog(this, "Enter a customer phone number.");
            return;
        }
        try {
            Customer found = Customer.customerLookUp(Long.parseLong(digits));
            accountInfo.removeAll();
            if (found == null) {
                customer = null;
                selectedCustomer.setText("No customer selected");
                accountStatus.setText("Customer Account(s) Found");
                JLabel missing = new JLabel("No account with phone number: " + phoneField.getText() + "!");
                missing.setForeground(new Color(190,50,50));
                missing.setFont(new Font("Arial", Font.BOLD, 16));
                accountInfo.add(missing);
            } else {
                customer = found;
                accountStatus.setText("Customer Account(s) Found");
                accountLine("Name: ", found.getFullName());
                accountLine("Phone: ", phoneField.getText());
                accountLine("Address: ", found.getAddress());
                accountLine("Transaction Types: ", "Card/Cash");
                JButton choose = link("Select this account");
                choose.addActionListener(e -> select(found));
                accountInfo.add(Box.createVerticalStrut(10));
                accountInfo.add(choose);
                select(found);
            }
            accountInfo.revalidate();
            accountInfo.repaint();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid phone number.");
        }
    }
    //displays user info
    private void accountLine(String label, String value) {
        JLabel line = new JLabel("<html><b>" + label + "</b>" + (value == null ? "" : value) + "</html>");
        line.setFont(new Font("Arial", Font.PLAIN, 16));
        accountInfo.add(line);
    }

    //if employee enters a phone number, it will be compared to all customers phone to see if there
    //is a match then selects the one that matches and autofills their information.
    private void select(Customer found) {
        customer = found;
        selectedCustomer.setText("Selected: " + found.getFullName());
        if (found.hasCard()) {
            PaymentCard saved = found.getCard();
            cardNumber.setText(saved.getCardNumber());
            expiry.setText(saved.getExpDate());
            cvv.setText(saved.getCvv());
            zip.setText(saved.getZipCode());
        }
    }

    //Activates when employee is taken to customerPage to enter in new customer data, takes values and stores them in an array.
    void customerEntered(Customer newCustomer, String payType, String number, String exp, String security, String postal, String signed) {
        customer = newCustomer;
        phoneField.setText(String.valueOf(newCustomer.getPhone_number()));
        selectedCustomer.setText("Selected: " + newCustomer.getFullName());
        payment.setSelectedItem(payType);
        cardNumber.setText(number);
        expiry.setText(exp);
        cvv.setText(security);
        zip.setText(postal);
        signature.setText(signed);
        accountStatus.setText("Customer information entered");
        accountInfo.removeAll();
        accountInfo.add(new JLabel(newCustomer.getFullName()));
        accountInfo.revalidate();
        accountInfo.repaint();
        showPage("checkout");
    }
    //activates when back-button is clicked in the customerPage.
    void cancelCustomerEntry(){
        showPage("checkout");
    }

    //Activates when employee clicks place order and while neither customer or their order is null.
    private void completePayment() {
        if (customer == null) {
            JOptionPane.showMessageDialog(this, "Find or enter a customer first.");
            return;
        }
        String type = (String) payment.getSelectedItem();
        String signed = signature.getText().trim();

        if ("Card".equalsIgnoreCase(type)) {
            if (cardNumber.getText().isBlank() || expiry.getText().isBlank() || cvv.getText().isBlank() || zip.getText().isBlank() || signed.isBlank()) {
                JOptionPane.showMessageDialog(this, "Complete all card information and signature.");
                return;
            }
            if (!customer.hasCard()) {
                customer.linkCard(new PaymentCard(cardNumber.getText().trim(), expiry.getText().trim(), cvv.getText().trim(), zip.getText().trim()));
            }
        }
        try {
            Checkout checkout = new Checkout(order, customer, type.toUpperCase(), false);
            if ("Card".equalsIgnoreCase(type)) checkout.capture_signature(signed);
            checkout.process_payment();
            receiptPage.displayReceipt(order, customer, type, signed);
            showPage("receipt");
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Checkout error", JOptionPane.WARNING_MESSAGE);
        }
    }

    //method to switch between pages
    private void showPage(String name) {
        top.setVisible(!name.equalsIgnoreCase("receipt"));
        cards.show(pageHost, name);
    }

    //shows the icons in the bottom of the page
    private JPanel footer() {
//        JPanel bar = new JPanel(new GridLayout(1,4));
//        bar.setBackground(Color.WHITE);
//        bar.setBorder(new MatteBorder(1,0,0,0,new Color(220,220,220)));
//        bar.setPreferredSize(new Dimension(0,72));
//        for (String s : new String[]{"⇥  log out","♙  User","▤  Menu","☷  More"}) {
//            JLabel label = new JLabel(s, SwingConstants.CENTER);
//            label.setForeground(new Color(165,165,165));
//            label.setFont(new Font("Arial", Font.PLAIN, 17));
//            bar.add(label);
//        }
//        return bar;
        JPanel bottomBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        bottomBar.setBackground(new Color(230, 230, 230));
        JButton logout = new JButton("Log out");
        bottomBar.add(logout);
        JButton user = new JButton("User");
        bottomBar.add(user);
        JButton menu = new JButton("Menu");
        bottomBar.add(menu);

        add(bottomBar, BorderLayout.SOUTH);

        logout.addActionListener(e -> {
            setVisible(false);
            Main.createLoginScreen();
        });

        user.addActionListener(e ->{
            setVisible(false);
            EmployeeLookUp testZone = new EmployeeLookUp();
        });

        menu.addActionListener(e -> {
            setVisible(false);
            Main.openMenuScreen(new EmployeeLookUp());
        });
        return bottomBar;
    }

    //Formats the money text to the dollar amount: $2 -> $2.00
    private static String money(double amount){
        return String.format("$%.2f", amount);
    }

    //attaches a hyperlink to the text that is selected.
    static JButton link(String text) {
        JButton b = new JButton("<html><u>" + text + "</u></html>");
        b.setFont(new Font("Arial", Font.PLAIN, 16));
        b.setForeground(new Color(77,183,232));
        b.setBorderPainted(false); b.setContentAreaFilled(false); b.setFocusPainted(false);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        return b;
    }

    //adds a background to any text selected
    static void style(JButton b, Color bg, Color fg) {
        b.setFont(new Font("Arial", Font.PLAIN, 19));
        b.setBackground(bg); b.setForeground(fg); b.setOpaque(true);
        b.setFocusPainted(false); b.setBorder(new EmptyBorder(20,20,20,20));
    }

}