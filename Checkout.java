public class Checkout {
    private String payment_type;
    private boolean is_card;
    private boolean requires_signature;
    private boolean for_delivery;

    private String signature;
    private Order order;
    private Customer customer;

    public Checkout(Order order, Customer customer, String payment_type, boolean for_delivery){

        if(order == null || customer == null){
            throw new IllegalArgumentException("Make sure that both order and customer are fully filled out before checkout!");
        }

        if(payment_type == null || (!payment_type.equalsIgnoreCase("CARD") && !payment_type.equalsIgnoreCase("CASH"))){
            throw new IllegalArgumentException("Payment must be either CASH or CARD!");
        }

        this.order = order;
        this.customer = customer;
        this.payment_type = payment_type;
        this.for_delivery = for_delivery;
        this.is_card = payment_type.equalsIgnoreCase("CARD");
        this.requires_signature = this.is_card;
    }

    public void capture_signature(String signature){
        if(signature != null && !signature.trim().isEmpty()){
            this.signature = signature.trim();
        }
    }

    public double process_payment(){
        if(is_card){
            if(!customer.hasCard()){
                throw new IllegalStateException("No card on file. Please add customers card info first.");
            }
            if(requires_signature && (signature == null || signature.trim().isEmpty())){
                throw new IllegalStateException("Please enter customers signature.");
            }
        }
        System.out.println("Order has been successfully processed");
        return order.total_cost();
    }

    public String getPayment_type() {
        return payment_type;
    }

    public boolean is_card() {
        return is_card;
    }

    public boolean getRequires_signature() {
        return requires_signature;
    }

    public boolean getFor_delivery() {
        return for_delivery;
    }

    public String getSignature() {
        return signature;
    }

}

