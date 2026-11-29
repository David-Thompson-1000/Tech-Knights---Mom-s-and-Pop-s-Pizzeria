public class Receipt {
    public Order order;
    public Customer customer;
    public Checkout checkout;
    public Employee employeeName;

    public Receipt(Order order, Customer customer, Checkout checkout, Employee employeeName){
        this.order = order;
        this.customer = customer;
        this. checkout = checkout;
        this.employeeName = employeeName;
    }

    public void print(){
        System.out.println("=====Mom and Pops pizzeria=====");
        System.out.println("Order ID:\t" + order.order_id);
        System.out.println("Customer Name:\t" + customer.getFullName());
        System.out.println("Customer Phone Number:\t" + customer.getPhone_number());
        if(checkout.getFor_delivery()){
            System.out.println("Type:\tDelivery To:");
            System.out.println("Address:\t" + customer.getAddress());
        } else{
            System.out.println("Type:\tPickup");
        }
        System.out.println(employeeName.getUser_name)

        System.out.println();
        System.out.println("Qty\tItem\tTotal");
        System.out.println("----------------------------");
        for(Menu_Item item : order.getItems()) {
            System.out.println(item.getQuantity() + "\t" + item.getMenu_item_Name() + "\t$" + (item.getPrice() * item.getQuantity()));
        }
        System.out.println("----------------------------");

        System.out.println("Total amount:\t" + order.total_cost());
        System.out.println("Transaction type:\t" + checkout.getPayment_type());
        System.out.println("Amount paid:\t" + order.total_cost());
        System.out.println("Change:\t$" + 0.00);
        if(checkout.is_card() && customer.hasCard()) {
            System.out.println("Card Number:\t" + customer.getCard().getMaskedCard());
            System.out.println("Signature:\t" + checkout.getSignature());
        }
        System.out.println("==================================");

    }

}
