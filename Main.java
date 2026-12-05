import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;



public class Main{

    public static String tempPizzaCrust = "";
    public static String tempPizzaSize = "";
    public static String tempPizzaSauce = "";
    public static ArrayList<Topping> tempToppings = new ArrayList<>();

    public static void main(String[] args) {
        //making the mnu
        Menu masterMenu = new Menu();

        // Drinks
        masterMenu.add_item(new Drink("Coke", 2.49f, "Small"));
        masterMenu.add_item(new Drink("Fanta", 2.49f, "Small"));
        masterMenu.add_item(new Drink("Sprite", 2.49f, "Small"));

        masterMenu.add_item(new Drink("Coke", 3.49f, "medium"));
        masterMenu.add_item(new Drink("Fanta", 3.49f, "medium"));
        masterMenu.add_item(new Drink("Sprite", 3.49f, "medium"));

        masterMenu.add_item(new Drink("Coke", 4.49f, "Large"));
        masterMenu.add_item(new Drink("Fanta", 4.49f, "Large"));
        masterMenu.add_item(new Drink("Sprite", 4.49f, "Large"));

        // Desserts
        masterMenu.add_item(new Side("Chocolate Chunk Cookie", 2.99f));
        masterMenu.add_item(new Side("Cinnamon Roll", 3.49f));
        masterMenu.add_item(new Side("Molten Lava Cake", 4.99f));

        // Preset Pizzas
        masterMenu.add_item(new Pizza("Cheese Pizza", 9.99F, "medium", "Marinara", "Regular"));
        masterMenu.add_item(new Pizza("Pepperoni Pizza", 11.99f, "medium", "Marinara", "Regular"));

        // Toppings pool
        masterMenu.add_item(new Topping("Cheese", "Cheese", 0.0f));
        masterMenu.add_item(new Topping("Onion", "Veggie", 0.75f));
        masterMenu.add_item(new Topping("Jalapeno", "Veggie", 0.75f));
        masterMenu.add_item(new Topping("Olives", "Veggie", 0.75f));
        masterMenu.add_item(new Topping("Mushrooms", "Veggie", 0.75f));
        masterMenu.add_item(new Topping("Pepperoni", "Meat", 1.25f));
        masterMenu.add_item(new Topping("Italian Sausage", "Meat", 1.25f));
        masterMenu.add_item(new Topping("Bacon", "Meat", 1.25f));
        masterMenu.add_item(new Topping("Beef", "Meat", 1.25f));
        masterMenu.add_item(new Topping("Premium Chicken", "Meat", 1.50f));

        SwingUtilities.invokeLater(() -> {
            createLoginScreen();
        });

    }

    //making the login screen (dante should be overwriting this)
    public static void createLoginScreen() {
        JFrame frame = new JFrame("Mom and Pops Pizza Palace - Login");
        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        frame.add(panel);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(40, 30, 80, 25);
        panel.add(userLabel);

        JTextField userText = new JTextField(20);
        userText.setBounds(130, 30, 180, 25);
        panel.add(userText);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(40, 70, 80, 25);
        panel.add(passwordLabel);

        JPasswordField passwordText = new JPasswordField(20);
        passwordText.setBounds(130, 70, 180, 25);
        panel.add(passwordText);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(150, 120, 90, 30);
        panel.add(loginButton);

        JLabel messageLabel = new JLabel("");
        messageLabel.setBounds(130, 160, 200, 25);
        panel.add(messageLabel);

        Login_Screen loginScreen = new Login_Screen();

        //connecting it to the login screen class
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String typedUser = userText.getText();
                String typedPassword = new String(passwordText.getPassword());

                boolean isValid = loginScreen.Sign_In(typedUser, typedPassword);

                if (isValid) {
                    messageLabel.setText("Login Successful!");
                    openMenuScreen(frame);
                } else {
                    messageLabel.setText("Invalid username or password.");
                }
            }
        });

        frame.setVisible(true);
    }

    public static void openMenuScreen(JFrame oldFrame) {

        final boolean[] isEditMode = {false};

        oldFrame.dispose();

        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        String dateString = currentDate.format(formatter);
        Order currentOrder = new Order(dateString);

        JFrame frame = new JFrame("Mom and Pops Pizza Palace - POS Terminal");
        frame.setSize(950, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setPreferredSize(new Dimension(320, 650));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        leftPanel.setBackground(new Color(240, 240, 240));

        JPanel topNav = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        topNav.setOpaque(false);
        JButton orderTabButton = new JButton("Order");
        JButton actionsTabButton = new JButton("Actions");
        JButton deleteItem = new JButton("Delete");
        topNav.add(orderTabButton);
        topNav.add(actionsTabButton);
        topNav.add(deleteItem).setVisible(false);
        leftPanel.add(topNav, BorderLayout.NORTH);

        DefaultListModel<String> orderListModel = new DefaultListModel<>();
        JList<String> orderList = new JList<>(orderListModel);
        JScrollPane orderScrollPane = new JScrollPane(orderList);
        leftPanel.add(orderScrollPane, BorderLayout.CENTER);
        ArrayList<Menu_Item> itemsInRow = new ArrayList<>();

        JButton checkoutBtn = createStyledButton("Checkout", new Color(40, 16, 200));
        leftPanel.add(checkoutBtn, BorderLayout.SOUTH);

        checkoutBtn.addActionListener(e -> {
            frame.setVisible(false);
            CheckoutPage.launch(currentOrder, frame);
        });


        frame.add(leftPanel, BorderLayout.WEST);

        JPanel cardContainer = new JPanel(new CardLayout());
        CardLayout cardLayout = (CardLayout) cardContainer.getLayout();

        Color pizzaColor = new Color(224, 86, 68);
        Color drinkColor = new Color(52, 140, 212);
        Color dessertColor = new Color(199, 81, 153);

        JPanel mainGridPanel = new JPanel(new GridLayout(3, 4, 10, 10));
        mainGridPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainGridPanel.setBackground(Color.WHITE);

        //JButton allPizzas = createStyledButton("All Pizzas", pizzaColor);
        JButton byoPizza = createStyledButton("BYO pizza", pizzaColor);
        JButton cheesePizza = createStyledButton("Cheese Pizza - $9.99", pizzaColor, "src/Cheese.png.jpg");
        JButton pepperoni = createStyledButton("Pepperoni - $11.99", pizzaColor, "src/pepperoni.png");

        //JButton allDrinks = createStyledButton("All Drinks", drinkColor);
        JButton coke = createStyledButton("Coke", drinkColor, "src/Coke.png");
        JButton fanta = createStyledButton("Fanta", drinkColor, "src/fanta.png");
        JButton sprite = createStyledButton("Sprite", drinkColor, "src/sprite.png");

        //JButton allDesserts = createStyledButton("All Desserts", dessertColor);
        JButton cookie = createStyledButton("Chocolate Chunk Cookie - $2.99", dessertColor, "src/C_C_Cookie.png");
        JButton cinnamon = createStyledButton("Cinnamon Roll - $3.49", dessertColor, "src/Cinnamon_Roll.png");
        JButton lava = createStyledButton("Molten Lava Cake - $4.99", dessertColor, "src/molten.png");

        //mainGridPanel.add(allPizzas);
        mainGridPanel.add(byoPizza);
        mainGridPanel.add(cheesePizza);
        mainGridPanel.add(pepperoni);
        //mainGridPanel.add(allDrinks);
        mainGridPanel.add(coke);
        mainGridPanel.add(fanta);
        mainGridPanel.add(sprite);
        //mainGridPanel.add(allDesserts);
        mainGridPanel.add(cookie);
        mainGridPanel.add(cinnamon);
        mainGridPanel.add(lava);

        // DRINK SIZES SUB-MENU
        JPanel cokeSubMenu = createDrinkSizePanel("Coke", drinkColor, cardLayout, cardContainer, currentOrder, orderListModel, itemsInRow);
        JPanel fantaSubMenu = createDrinkSizePanel("Fanta", drinkColor, cardLayout, cardContainer, currentOrder, orderListModel, itemsInRow);
        JPanel spriteSubMenu = createDrinkSizePanel("Sprite", drinkColor, cardLayout, cardContainer, currentOrder, orderListModel, itemsInRow);

        cardContainer.add(cokeSubMenu, "COKE_SUB");
        cardContainer.add(fantaSubMenu, "FANTA_SUB");
        cardContainer.add(spriteSubMenu, "SPRITE_SUB");

        coke.addActionListener(e -> cardLayout.show(cardContainer, "COKE_SUB"));
        fanta.addActionListener(e -> cardLayout.show(cardContainer, "FANTA_SUB"));
        sprite.addActionListener(e -> cardLayout.show(cardContainer, "SPRITE_SUB"));

        // BYO PIZZA: CRUST PANEL
        JPanel crustMenu = new JPanel(new BorderLayout());
        crustMenu.setBackground(Color.WHITE);
        JPanel crustTop = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton crustBack = new JButton("← Back");
        crustBack.addActionListener(e -> cardLayout.show(cardContainer, "MAIN"));
        crustTop.add(crustBack);
        crustMenu.add(crustTop, BorderLayout.NORTH);

        JPanel crustGrid = new JPanel(new GridLayout(1, 3, 10, 10));
        crustGrid.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        crustGrid.setBackground(Color.WHITE);

        JButton thinCrust = createStyledButton("Thin Crust", pizzaColor);
        JButton regularCrust = createStyledButton("Regular Crust", pizzaColor);
        JButton thickCrust = createStyledButton("Thick Crust", pizzaColor);

        thinCrust.addActionListener(e -> {

            if (!isEditMode[0]) {
                tempPizzaCrust = "Thin Crust"; cardLayout.show(cardContainer, "PIZZA_SIZE");
            } else {
                tempPizzaCrust = null;
                tempPizzaCrust = "Thin Crust"; cardLayout.show(cardContainer, "PIZZA_SIZE");
            }


        });
        regularCrust.addActionListener(e -> {

            if(!isEditMode[0]){
                tempPizzaCrust = "Regular Crust"; cardLayout.show(cardContainer, "PIZZA_SIZE");
            } else {
                tempPizzaCrust = null;
                tempPizzaCrust = "Regular Crust"; cardLayout.show(cardContainer, "PIZZA_SIZE");
            }


        });
        thickCrust.addActionListener(e -> {

            if(!isEditMode[0]){
                tempPizzaCrust = "Thick Crust"; cardLayout.show(cardContainer, "PIZZA_SIZE");
            } else {
                tempPizzaCrust = null;
                tempPizzaCrust = "Thick Crust"; cardLayout.show(cardContainer, "PIZZA_SIZE");
            }

        });

        crustGrid.add(thinCrust); crustGrid.add(regularCrust); crustGrid.add(thickCrust);
        crustMenu.add(crustGrid, BorderLayout.CENTER);

        // BYO PIZZA: SIZE PANEL
        JPanel sizeMenu = new JPanel(new BorderLayout());
        sizeMenu.setBackground(Color.WHITE);
        JPanel sizeTop = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton sizeBack = new JButton("← Back");
        sizeBack.addActionListener(e -> cardLayout.show(cardContainer, "PIZZA_CRUST"));
        sizeTop.add(sizeBack);
        sizeMenu.add(sizeTop, BorderLayout.NORTH);

        JPanel sizeGrid = new JPanel(new GridLayout(1, 3, 10, 10));
        sizeGrid.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        sizeGrid.setBackground(Color.WHITE);

        JButton sizeSmall = createStyledButton("Small - $10.99", pizzaColor);
        JButton sizeMed = createStyledButton("Medium - $12.99", pizzaColor);
        JButton sizeLarge = createStyledButton("Large - $14.99", pizzaColor);

        sizeSmall.addActionListener(e -> {

            tempPizzaSize = "Small"; cardLayout.show(cardContainer, "PIZZA_SAUCE");

        });
        sizeMed.addActionListener(e -> {

            if(!isEditMode[0]){
                tempPizzaSize = "Medium"; cardLayout.show(cardContainer, "PIZZA_SAUCE");
            } else {
                tempPizzaSize = null;
                tempPizzaSize = "Medium"; cardLayout.show(cardContainer, "PIZZA_SAUCE");
            }

        });
        sizeLarge.addActionListener(e -> {
            if(!isEditMode[0]) {
                tempPizzaSize = "Large"; cardLayout.show(cardContainer, "PIZZA_SAUCE");
            } else {
                tempPizzaSize = null;
                tempPizzaSize = "Large"; cardLayout.show(cardContainer, "PIZZA_SAUCE");
            }
        });

        sizeGrid.add(sizeSmall); sizeGrid.add(sizeMed); sizeGrid.add(sizeLarge);
        sizeMenu.add(sizeGrid, BorderLayout.CENTER);

        // BYO PIZZA: SAUCE PANEL
        JPanel sauceMenu = new JPanel(new BorderLayout());
        sauceMenu.setBackground(Color.WHITE);
        JPanel sauceTop = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton sauceBack = new JButton("← Back");
        sauceBack.addActionListener(e -> cardLayout.show(cardContainer, "PIZZA_SIZE"));
        sauceTop.add(sauceBack);
        sauceMenu.add(sauceTop, BorderLayout.NORTH);

        JPanel sauceGrid = new JPanel(new GridLayout(1, 2, 10, 10));
        sauceGrid.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        sauceGrid.setBackground(Color.WHITE);

        JButton marinara = createStyledButton("Marinara", pizzaColor);
        JButton alfredo = createStyledButton("Alfredo", pizzaColor);

        marinara.addActionListener(e -> { tempPizzaSauce = "Marinara"; cardLayout.show(cardContainer, "PIZZA_TOPPINGS"); });
        alfredo.addActionListener(e -> { tempPizzaSauce = "Alfredo"; cardLayout.show(cardContainer, "PIZZA_TOPPINGS"); });

        sauceGrid.add(marinara); sauceGrid.add(alfredo);
        sauceMenu.add(sauceGrid, BorderLayout.CENTER);

        // BYO PIZZA: TOPPINGS PANEL (Cheese included here)
        JPanel toppingsMenu = new JPanel(new BorderLayout());
        toppingsMenu.setBackground(Color.WHITE);
        JPanel topBarToppings = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton backToSauce = new JButton("← Back");
        backToSauce.addActionListener(e -> cardLayout.show(cardContainer, "PIZZA_SAUCE"));
        topBarToppings.add(backToSauce);
        toppingsMenu.add(topBarToppings, BorderLayout.NORTH);

        JPanel toppingsGrid = new JPanel(new GridLayout(4, 3, 10, 10));
        toppingsGrid.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        toppingsGrid.setBackground(Color.WHITE);

        JButton t1 = createStyledButton("Cheese", pizzaColor);
        JButton t2 = createStyledButton("Onion - $0.75", pizzaColor);
        JButton t3 = createStyledButton("Jalapeno - $0.75", pizzaColor);
        JButton t4 = createStyledButton("Olives - $0.75", pizzaColor);
        JButton t5 = createStyledButton("Mushrooms - $0.75", pizzaColor);
        JButton t6 = createStyledButton("Pepperoni - $1.25", pizzaColor);
        JButton t7 = createStyledButton("Italian Sausage - $1.25", pizzaColor);
        JButton t8 = createStyledButton("Bacon - $1.25", pizzaColor);
        JButton t9 = createStyledButton("Beef - $1.25", pizzaColor);
        JButton t10 = createStyledButton("Premium Chicken - $1.50", pizzaColor);

        tempToppings.clear();
        t1.addActionListener(e -> tempToppings.add(new Topping("Cheese", "Cheese", 0.0f)));
        t2.addActionListener(e -> tempToppings.add(new Topping("Onion", "Veggie", 0.75f)));
        t3.addActionListener(e -> tempToppings.add(new Topping("Jalapeno", "Veggie", 0.75f)));
        t4.addActionListener(e -> tempToppings.add(new Topping("Olives", "Veggie", 0.75f)));
        t5.addActionListener(e -> tempToppings.add(new Topping("Mushrooms", "Veggie", 0.75f)));
        t6.addActionListener(e -> tempToppings.add(new Topping("Pepperoni", "Meat", 1.25f)));
        t7.addActionListener(e -> tempToppings.add(new Topping("Italian Sausage", "Meat", 1.25f)));
        t8.addActionListener(e -> tempToppings.add(new Topping("Bacon", "Meat", 1.25f)));
        t9.addActionListener(e -> tempToppings.add(new Topping("Beef", "Meat", 1.25f)));
        t10.addActionListener(e -> tempToppings.add(new Topping("Premium Chicken", "Meat", 1.50f)));

        toppingsGrid.add(t1); toppingsGrid.add(t2); toppingsGrid.add(t3);
        toppingsGrid.add(t4); toppingsGrid.add(t5); toppingsGrid.add(t6);
        toppingsGrid.add(t7); toppingsGrid.add(t8); toppingsGrid.add(t9);
        toppingsGrid.add(t10);

        JButton finishPizzaBtn = createStyledButton("Finish & Add Pizza", new Color(40, 167, 69));
        finishPizzaBtn.addActionListener(e -> {

            Pizza customPizza;
            double basePrice = 10.99; // Default Small
            if (tempPizzaSize.equalsIgnoreCase("Medium")) {
                basePrice = 12.99;
            } else if (tempPizzaSize.equalsIgnoreCase("Large")) {
                basePrice = 14.99;
            }

            //getting total of the topping prices
            double toppingsTotal = 0.0;

            for(Topping t : tempToppings) {
                toppingsTotal += t.extra_cost;
            }

            double finalPrice = basePrice + toppingsTotal;
            finalPrice = Math.round(finalPrice * 100.0) / 100.0;

            if(!isEditMode[0]) {

                customPizza = new Pizza("Custom BYO Pizza", (float) finalPrice, tempPizzaSize, tempPizzaSauce, tempPizzaCrust);

                for (Topping t : tempToppings) {
                    customPizza.add_topping(t);
                }


                currentOrder.add_item(customPizza);
                orderListModel.addElement(customPizza.menu_item_name + " - $" + String.format("%.2f", customPizza.price));
                itemsInRow.add(customPizza);
                orderListModel.addElement("   • " + tempPizzaSize + " | " + tempPizzaCrust + " | " + tempPizzaSauce);
                itemsInRow.add(customPizza);

                for (Topping t : tempToppings) {
                    orderListModel.addElement("     " + t.topping_name);
                    itemsInRow.add(customPizza);
                }
            }

            cardLayout.show(cardContainer, "MAIN");
        });
        toppingsGrid.add(finishPizzaBtn);
        toppingsMenu.add(toppingsGrid, BorderLayout.CENTER);

        cardContainer.add(mainGridPanel, "MAIN");
        cardContainer.add(cokeSubMenu, "COKE_SUB");
        cardContainer.add(fantaSubMenu, "FANTA_SUB");
        cardContainer.add(spriteSubMenu, "SPRITE_SUB");
        cardContainer.add(crustMenu, "PIZZA_CRUST");
        cardContainer.add(sizeMenu, "PIZZA_SIZE");
        cardContainer.add(sauceMenu, "PIZZA_SAUCE");
        cardContainer.add(toppingsMenu, "PIZZA_TOPPINGS");

        frame.add(cardContainer, BorderLayout.CENTER);

        byoPizza.addActionListener(e -> {
            isEditMode[0] = false;              // Turning off edit mode
            actionsTabButton.setText("Actions");//resetting action button
            deleteItem.setVisible(false);
            tempToppings.clear();
            cardLayout.show(cardContainer, "PIZZA_CRUST");
        });

        cheesePizza.addActionListener(e -> {
            Pizza p = new Pizza("Cheese Pizza", 9.99F, "medium", "Marinara", "Regular");
            currentOrder.add_item(p);
            orderListModel.addElement(p.menu_item_name + " - $" + String.format("%.2f", p.price));
            itemsInRow.add(p);
        });

        pepperoni.addActionListener(e -> {
            Pizza p = new Pizza("Pepperoni Pizza", 11.99F, "medium", "Marinara", "Regular");
            currentOrder.add_item(p);
            orderListModel.addElement(p.menu_item_name + " - $" + String.format("%.2f", p.price));
            itemsInRow.add(p);
        });

        cookie.addActionListener(e -> {
            Side s = new Side("Chocolate Chunk Cookie", 2.99f);
            currentOrder.add_item(s);
            orderListModel.addElement(s.menu_item_name + " - $" + String.format("%.2f", s.price));
            itemsInRow.add(s);
        });

        cinnamon.addActionListener(e -> {
            Side s = new Side("Cinnamon Roll", 3.49f);
            currentOrder.add_item(s);
            orderListModel.addElement(s.menu_item_name + " - $" + String.format("%.2f", s.price));
            itemsInRow.add(s);
        });

        lava.addActionListener(e -> {
            Side s = new Side("Molten Lava Cake", 4.99f);
            currentOrder.add_item(s);
            orderListModel.addElement(s.menu_item_name + " - $" + String.format("%.2f", s.price));
            itemsInRow.add(s);
        });

        JPanel bottomBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        bottomBar.setBackground(new Color(230, 230, 230));
        JButton logout = new JButton("Log out");
        bottomBar.add(logout);
        JButton user = new JButton("User");
        bottomBar.add(user);
        bottomBar.add(new JButton("Menu"));
        frame.add(bottomBar, BorderLayout.SOUTH);

        logout.addActionListener(e -> {
            frame.setVisible(false);
            createLoginScreen();
        });

        user.addActionListener(e ->{
            frame.setVisible(false);
            EmployeeLookUp testZone = new EmployeeLookUp();
        });

        actionsTabButton.addActionListener(e -> {

            isEditMode[0] = !isEditMode[0]; //literally the only way that this worked for some reason. Needs to be final, is a pain to make final.

            if (isEditMode[0]) {

                actionsTabButton.setText("Done");
                deleteItem.setVisible(true);

            } else {

                actionsTabButton.setText("Actions");
                deleteItem.setVisible(false);

            }

        });

        orderList.addMouseListener(new MouseAdapter() { //click on the item to mark it as the one that we are interacting with.
            @Override
            public void mouseClicked(MouseEvent e) {

                if (!isEditMode[0]) {
                    return;
                }

                int selectedIndex = orderList.locationToIndex(e.getPoint());
                /*
                if (selectedIndex >= 0) {
                    String selectedItem = orderListModel.getElementAt(selectedIndex);

                    if(selectedItem.contains("Coke")){
                        cardLayout.show(cardContainer, "COKE_SUB");
                    } else
                    if(selectedItem.contains("Fanta")){
                        cardLayout.show(cardContainer, "FANTA_SUB");
                    } else
                    if(selectedItem.contains("Sprite")){
                        cardLayout.show(cardContainer, "SPRITE_SUB");
                    } else
                    if(selectedItem.contains("BYO")) {
                        cardLayout.show(cardContainer,"PIZZA_CRUST");

                    }

                }*/
            }
        });

        deleteItem.addActionListener(e -> { //delete the item button

            int selectedIndex = orderList.getSelectedIndex(); //grab the item

            if (selectedIndex == -1) { //if it ain't there, it ain't there. Don't bother
                return;
            }

            Menu_Item selectedItem = itemsInRow.get(selectedIndex); //get the item in its other branch

            currentOrder.remove_item(selectedItem); //get rid of it.

            for (int i = itemsInRow.size() - 1; i >= 0; i--) { //this is here for BYO which has multiple rows, making sure they all get deleted.

                if (itemsInRow.get(i) == selectedItem) {
                    itemsInRow.remove(i);
                    orderListModel.remove(i);
                }
            }
        });

        frame.setVisible(true);
    }

    //method for making buttons so i dont have to keep doing it
    private static JButton createStyledButton(String text, Color bg) {
        JButton button = new JButton("<html><center>" + text + "</center></html>");
        button.setBackground(bg);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(false);
        return button;
    }

    //same method as the other but this one includes images.
    private static JButton createStyledButton(String text, Color bg, String imagePath) {
        JButton button = new JButton();
        button.setText("<html><center>" + text + "</center></html>");

        if (imagePath != null && !imagePath.isEmpty()) {
            ImageIcon icon = new ImageIcon(imagePath);
            Image scaledImg = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
            button.setIcon(new ImageIcon(scaledImg));
            button.setHorizontalTextPosition(SwingConstants.CENTER);
            button.setVerticalTextPosition(SwingConstants.BOTTOM);
        }

        button.setBackground(bg);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(false);
        return button;
    }

    //method for making that smaller menu for items that need it
    private static JPanel createSubMenu(String title, Color btnColor, CardLayout cardLayout, JPanel container, String backTarget, String[] options, java.util.function.Consumer<String> onSelect) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton backBtn = new JButton("← Back");
        backBtn.addActionListener(e -> cardLayout.show(container, backTarget));
        topBar.add(backBtn);
        JLabel titleLbl = new JLabel("  " + title);
        titleLbl.setFont(new Font("Arial", Font.BOLD, 16));
        topBar.add(titleLbl);
        panel.add(topBar, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(2, 2, 10, 10));
        grid.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        grid.setBackground(Color.WHITE);

        for (String opt : options) {
            JButton optBtn = createStyledButton(opt, btnColor);
            optBtn.addActionListener(e -> onSelect.accept(opt));
            grid.add(optBtn);
        }
        panel.add(grid, BorderLayout.CENTER);
        return panel;
    }

    //making the size panel so I don't have to keep doing ti
    private static JPanel createDrinkSizePanel(String drinkName, Color color, CardLayout cardLayout, JPanel container, Order order, DefaultListModel<String> model, ArrayList<Menu_Item> itemsInRow) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton back = new JButton("← Back");
        back.addActionListener(e -> cardLayout.show(container, "MAIN"));
        top.add(back);
        panel.add(top, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(1, 3, 10, 10));
        grid.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        grid.setBackground(Color.WHITE);

        JButton small = createStyledButton("Small - $2.49", color);
        JButton med = createStyledButton("Medium - $3.49", color);
        JButton large = createStyledButton("Large - $4.49", color);

        small.addActionListener(e -> {
            Drink d = new Drink(drinkName, 2.49f, "Small");
            order.add_item(d);
            model.addElement(d.menu_item_name + " (Small) - $" + String.format("%.2f", d.price));
            itemsInRow.add(d);
            cardLayout.show(container, "MAIN");
        });
        med.addActionListener(e -> {
            Drink d = new Drink(drinkName, 3.49f, "medium");
            order.add_item(d);
            model.addElement(d.menu_item_name + " (medium) - $" + String.format("%.2f", d.price));
            itemsInRow.add(d);
            cardLayout.show(container, "MAIN");
        });
        large.addActionListener(e -> {
            Drink d = new Drink(drinkName, 4.49f, "Large");
            order.add_item(d);
            model.addElement(d.menu_item_name + " (Large) - $" + String.format("%.2f", d.price));
            itemsInRow.add(d);
            cardLayout.show(container, "MAIN");
        });

        grid.add(small);
        grid.add(med);
        grid.add(large);
        panel.add(grid, BorderLayout.CENTER);

        return panel;
    }
}

