import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import java.awt.*;


//CUSTOMER PAGE
class CustomerPage extends JPanel {
    private final CheckoutPage checkout;
    private final JTextField firstName = new JTextField();
    private final JTextField lastName = new JTextField();
    private final JTextField phone = new JTextField();
    private final JTextField address = new JTextField();

    private final JComboBox<String> payment = new JComboBox<>(new String[]{"Cash", "Card"});
    private final JTextField cardNumber = new JTextField();
    private final JTextField expiry = new JTextField();
    private final JTextField cvv = new JTextField();
    private final JTextField zip = new JTextField();
    private final JTextField signatureField = new JTextField();
    private final JPanel cardFields = new JPanel(new GridLayout(0, 2, 8, 8));
    private final JCheckBox createAccount = new JCheckBox("Create customer account", true);

    public CustomerPage(CheckoutPage checkout) {
        this.checkout = checkout;
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setBorder(new EmptyBorder(20,25,15,25));

        JLabel heading = new JLabel("Customer Information");
        heading.setFont(new Font("Ariel", Font.PLAIN,23));
        add(heading, BorderLayout.NORTH);

        JPanel form = new JPanel();
        form.setBackground(Color.WHITE);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        addInput(form, "First Name:", firstName);
        addInput(form, "Last Name:", lastName);
        addInput(form, "Phone Number:", phone);
        addInput(form, "Address:", address);

        JLabel paymentHeading = new JLabel("Payment Information");
        paymentHeading.setFont(new Font("Ariel", Font.PLAIN, 22));
        paymentHeading.setBorder(new EmptyBorder(10, 0, 10, 0));
        form.add(paymentHeading);

        JPanel typeRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        typeRow.setBackground(Color.WHITE);
        JLabel typeLabel = new JLabel("Transaction Type:");
        typeLabel.setFont(new Font("Ariel", Font.BOLD, 17));
        payment.setFont(new Font("Ariel", Font.BOLD, 17));
        typeRow.add(typeLabel);
        typeRow.add(payment);
        form.add(typeRow);

        cardFields.setBackground(Color.WHITE);
        addCardInput("Debit/Credit Card Number:", cardNumber);
        addCardInput("Month/Year:", expiry);
        addCardInput("CVV:", cvv);
        addCardInput("Billing Zip Code:", zip);
        addCardInput("Signature:", signatureField);
        cardFields.setVisible(false);
        form.add(cardFields);

        createAccount.setFont(new Font("Ariel", Font.PLAIN, 17));
        createAccount.setBackground(Color.WHITE);
        form.add(createAccount);

        payment.addActionListener(e -> {
            boolean show = "Card".equalsIgnoreCase((String)payment.getSelectedItem());
            cardFields.setVisible(show);
            if(!show){
                clearForm();
                revalidate();
                repaint();
            }
        });

        JScrollPane scroll = new JScrollPane(form);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(Color.WHITE);
        add(scroll, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 8));
        actions.setBackground(Color.WHITE);
        JButton back = new JButton("Back to Checkout");
        JButton continueButton = new JButton("Continue to Checkout");
        CheckoutPage.style(back, new Color(170,170,170), Color.WHITE);
        CheckoutPage.style(continueButton, new Color(80,100,240), Color.WHITE);
        back.addActionListener(e -> checkout.cancelCustomerEntry());
        continueButton.addActionListener(e -> saveCustomer());
        actions.add(back);
        actions.add(continueButton);
        add(actions, BorderLayout.SOUTH);
    }

    private void addInput(JPanel panel, String label, JTextField field) {
        JPanel row = new JPanel(new BorderLayout(12, 5));
        row.setBackground(Color.WHITE);
        row.setBorder(new EmptyBorder(7, 0, 7, 0));
        JLabel caption = new JLabel(label);
        caption.setFont(new Font("Ariel", Font.BOLD, 17));
        field.setFont(new Font("Ariel", Font.BOLD, 17));
        field.setBorder(new MatteBorder(0, 0, 1, 0, Color.BLACK));
        row.add(caption, BorderLayout.WEST);
        row.add(field, BorderLayout.CENTER);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        panel.add(row);
    }

    private void addCardInput(String label, JTextField field) {
        JLabel caption = new JLabel(label);
        caption.setFont(new Font("Ariel", Font.BOLD, 17));
        field.setFont(new Font("Ariel", Font.BOLD, 17));
        cardFields.add(caption);
        cardFields.add(field);
    }

    private void saveCustomer() {
        String f = firstName.getText().trim();
        String l = lastName.getText().trim();
        String p = phone.getText().replaceAll("\\D", "");
        String a = address.getText().trim();
        String type = (String)payment.getSelectedItem();

        if (f.isBlank() || l.isBlank() || p.isBlank() || a.isBlank()) {
            JOptionPane.showMessageDialog(this, "Please complete First Name, Last Name, Phone Number, and Address.");
            return;
        }

        long phoneNumber;
        try {
            phoneNumber = Long.parseLong(p);
        }
        catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid phone number.");
            return;
        }

        if (Customer.customerLookUp(phoneNumber) != null) {
            JOptionPane.showMessageDialog(this, "That phone number already has a customer account. Search for it at checkout.");
            return;
        }

        String number = cardNumber.getText().trim();
        String exp = expiry.getText().trim();
        String security = cvv.getText().trim();
        String postal = zip.getText().trim();
        String signed = signatureField.getText().trim();
        Customer newCustomer = new Customer(phoneNumber, f, l, a);

        if ("Card".equalsIgnoreCase(type)) {
            if (cardNumber.getText().isBlank() || expiry.getText().isBlank() || cvv.getText().isBlank() || zip.getText().isBlank() || signatureField.getText().isBlank()) {
                JOptionPane.showMessageDialog(this, "Please complete all card information and signature.");
                return;
            }
            newCustomer.linkCard(new PaymentCard(number,exp,security,postal));
        }

        if (createAccount.isSelected()) {
            Customer.addCustomer(newCustomer);
            checkout.customerEntered(newCustomer,type,number,exp,security,postal,signed);
        }
    }

    void clearForm() {
        firstName.setText("");
        lastName.setText("");
        phone.setText("");
        address.setText("");
        clearCard();
        payment.setSelectedItem("Cash");
        createAccount.setSelected(true);
        cardFields.setVisible(false);
    }

    private void clearCard() {
        cardNumber.setText(""); expiry.setText(""); cvv.setText(""); zip.setText(""); signatureField.setText("");
    }

}