import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;
import java.awt.*;
import java.util.ArrayList;

public class EmployeeLookUp extends JFrame {

    ArrayList<Employee> employeeList = new ArrayList<>();
    private final CardLayout cards = new CardLayout();
    private final JPanel pageHost = new JPanel(cards);

    private final JTextField phoneField = new JTextField();
    private final JLabel accountStatus = new JLabel(" ");
    private final JPanel accountInfo = new JPanel();
    private final JLabel profileImage = new JLabel();

    public EmployeeLookUp() {
        Employee testEmployee = new Employee();
        testEmployee.name = "Jane Doe";
        testEmployee.username = "admin";
        testEmployee.password = "password123";
        testEmployee.userID = 1;
        employeeList.add(testEmployee);
        setTitle("Mom and Pop's Pizzeria - Employee Profile");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 700);
        setMinimumSize(new Dimension(900, 650));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Color.WHITE);
        root.add(pageHost, BorderLayout.CENTER);
        root.add(footer(), BorderLayout.SOUTH);

        pageHost.add(buildCheckout());
        cards.show(pageHost,"checkout");

        root.add(pageHost, BorderLayout.CENTER);
        root.add(footer(), BorderLayout.SOUTH);

        setContentPane(root);
        setVisible(true);
    }

    private JPanel buildCheckout() {
        JPanel whole = new JPanel(new GridLayout(1, 2));
        whole.setBackground(Color.WHITE);
        whole.add(EmployeeNameColumn());
        whole.add(employeeInfoColumn());
        return whole;
    }

    private JPanel EmployeeNameColumn() {

        JPanel left = new JPanel(new BorderLayout());
        left.setBackground(Color.WHITE);
        left.setBorder(new MatteBorder(0, 0, 0, 2, new Color(220,220,220)));

        JLabel heading = new JLabel("Employee Profile");
        heading.setFont(new Font("Arial", Font.PLAIN, 18));
        heading.setBorder(new CompoundBorder(new MatteBorder(0,0,2,0,new Color(220,220,220)),
                new EmptyBorder(18,22,14,10)));
        left.add(heading, BorderLayout.NORTH);

        JPanel items = new JPanel();
        items.setBackground(Color.WHITE);
        items.setLayout(new BoxLayout(items, BoxLayout.Y_AXIS));
        items.setBorder(new EmptyBorder(25,25,10,12));
        int count = 0;
        if (employeeList != null) for (Object obj : employeeList) {

            JButton row = new JButton(employeeList.get(count).name);
            row.setFont(new Font("Arial", Font.PLAIN, 17));
            row.setBorderPainted(true);
            JLabel employeeName = new JLabel("Name: " + employeeList.get(count).name);
            JLabel employeeUserName = new JLabel("Username: " + employeeList.get(count).username);
            JLabel employeePassword = new JLabel("Password: " + employeeList.get(count).password);
            JLabel employeeUserID = new JLabel("UserID: " + employeeList.get(count).userID);

            items.add(row);
            items.add(Box.createVerticalStrut(14));
            count++;

            row.addActionListener(e -> {

                accountInfo.removeAll();

                accountInfo.add(profileImage);
                accountInfo.add(employeeName);
                accountInfo.add(employeeUserName);
                accountInfo.add(employeePassword);
                accountInfo.add(employeeUserID);

                accountInfo.revalidate();
                accountInfo.repaint();

            });
        }

        left.add(items, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout(8,25));
        bottom.setBackground(Color.WHITE);
        bottom.setBorder(new EmptyBorder(12,24,20,12));
        JPanel totalRow = new JPanel(new BorderLayout());
        totalRow.setBackground(Color.WHITE);

        return left;
    }

    private JPanel employeeInfoColumn() {
        //setLayout(null);
        JPanel right = new JPanel();
        right.setBackground(Color.WHITE);
        right.setBorder(new EmptyBorder(20,18,18,18));
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));

        JPanel searchRow = new JPanel(new BorderLayout(7,7));
        searchRow.setBackground(Color.WHITE);
        phoneField.setFont(new Font("Arial", Font.PLAIN, 17));
        phoneField.setBorder(new CompoundBorder(new LineBorder(Color.BLACK,2,true), new EmptyBorder(9,9,9,9)));

        accountStatus.setFont(new Font("Arial", Font.PLAIN, 22));
        accountInfo.setBackground(Color.WHITE);
        accountInfo.setLayout(new BoxLayout(accountInfo, BoxLayout.Y_AXIS));

        ImageIcon silhouette = new ImageIcon("src/Profile Silhouette.png");
        Image scaledImage = silhouette.getImage().getScaledInstance(125,125,Image.SCALE_DEFAULT); //turns out Stack Overflow is a very useful site at times. Someone else had this same question at some point.
        profileImage.setIcon(new ImageIcon(scaledImage));

        right.add(accountInfo);

        return right;
    }

    private JPanel footer() {
        /*JPanel bar = new JPanel(new GridLayout(1,4));
        bar.setBackground(Color.WHITE);
        bar.setBorder(new MatteBorder(1,0,0,0,new Color(220,220,220)));
        bar.setPreferredSize(new Dimension(0,72));
        for (String s : new String[]{"⇥  log out","♙  User","▤  Menu","☷  More"}) {
            JLabel label = new JLabel(s, SwingConstants.CENTER);
            label.setForeground(new Color(165,165,165));
            label.setFont(new Font("Arial", Font.PLAIN, 17));
            bar.add(label);
        }*/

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

        menu.addActionListener(e -> {
            setVisible(false);
            Main.openMenuScreen(new EmployeeLookUp());
        });



        return bottomBar;
    }

    static JButton link(String text) {
        JButton b = new JButton("<html><u>" + text + "</u></html>");
        b.setFont(new Font("Arial", Font.PLAIN, 16));
        b.setForeground(new Color(77,183,232));
        b.setBorderPainted(false); b.setContentAreaFilled(false); b.setFocusPainted(false);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        return b;
    }

    static void style(JButton b, Color bg, Color fg) {
        b.setFont(new Font("Arial", Font.PLAIN, 19));
        b.setBackground(bg); b.setForeground(fg); b.setOpaque(true);
        b.setFocusPainted(false); b.setBorder(new EmptyBorder(20,20,20,20));
    }
    //this part is just hard coded for the pages to run it still needs to be connected with yalls part.

}

