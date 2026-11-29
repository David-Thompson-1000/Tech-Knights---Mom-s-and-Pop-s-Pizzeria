import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ReceiptPage extends JPanel {
    private final JPanel content = new JPanel();

    public ReceiptPage() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        content.setLayout(new BoxLayout(content,BoxLayout.Y_AXIS));
        content.setBackground(Color.WHITE);
        content.setBorder(new EmptyBorder(34,42,30,30));
        JScrollPane scroll = new JScrollPane(content);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(Color.WHITE);
        add(scroll,BorderLayout.CENTER);
    }

    public void displayReceipt(Order order,Customer customer,String paymentType,String signature) {
        if(order==null||customer==null) throw new IllegalArgumentException("Order and customer are required.");
        content.removeAll();

        JLabel heading = new JLabel("Order Confirmation   ✔");
        heading.setFont(new Font("Arial",Font.PLAIN,24));
        heading.setBorder(new EmptyBorder(0,0,18,0));
        content.add(heading);

        addLine("Order:",String.format("#%02d",order.order_id));
        addLine("Name:",customer.getFullName());
        addLine("Phone Number:",String.valueOf(customer.getPhone_number()));
        addLine("Address:",customer.getAddress());
        addLine("Transaction Type:",paymentType);
        if("Card".equalsIgnoreCase(paymentType)&&customer.hasCard()) {
            addLine("Card Number:",customer.getCard().getMaskedCard());
            addLine("Signature:",signature);
        }
        addLine("Total Amount Paid:",money(order.total_cost()));

        content.add(Box.createVerticalStrut(25));
        JLabel divider = new JLabel("-----------------------------------------------");
        divider.setFont(new Font("Arial",Font.PLAIN,17));
        content.add(divider);
        JLabel business = new JLabel("Mom's and Pop's Pizzeria");
        business.setFont(new Font("Arial",Font.BOLD,18));
        business.setBorder(new EmptyBorder(14,0,8,0));
        content.add(business);
        addLine("Amount Paid:",money(order.total_cost()));
        addLine("Change:","$0.00");

        content.revalidate();
        content.repaint();
    }

    private void addLine(String label,String value) {
        JLabel line = new JLabel("<html><b>"+label+"</b> "+(value==null?"":value)+"</html>");
        line.setFont(new Font("Arial",Font.PLAIN,18));
        line.setBorder(new EmptyBorder(7,20,7,0));
        line.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(line);
    }

    private String money(double amount) { return String.format("$%.2f",amount); }
}