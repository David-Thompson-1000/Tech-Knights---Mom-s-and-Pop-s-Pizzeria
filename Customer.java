import java.util.ArrayList;

public class Customer {
    private long phone_number;
    private String firstName;
    private String lastName;
    private String address;
    private PaymentCard card;

    private static ArrayList<Customer> customers = new ArrayList<>();

    public Customer(){

    }

    public Customer(long phone_number, String firstName, String lastName, String address){
        this(phone_number, firstName, lastName, address, null);
    }

    public Customer(long phone_number, String firstName, String lastName, String address, PaymentCard card){
        this.phone_number = phone_number;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.card = card;
    }
    public static void addCustomer(Customer customer){
        if(customerLookUp(customer.getPhone_number()) == null) {
            customers.add(customer);
        }else{
            System.out.println("Phone number already in use with customer account!");
        }
    }

    public static Customer customerLookUp(long phonenumber){
        for(Customer custumer : customers){
            if(custumer.getPhone_number() == phonenumber){
                return custumer;
            }
        }
        return null;
    }

    public long getPhone_number(){
        return this.phone_number;
    }
    public String getFirstName(){
        return this.firstName;
    }
    public String getLastName(){
        return this.lastName;
    }
    public String getFullName(){
        return this.firstName + " " + this.lastName;
    }

    public String getAddress() {
        return address;
    }

    public PaymentCard getCard() {
        return this.card;
    }

    public void linkCard(PaymentCard card){
        this.card = card;
    }

    public boolean hasCard(){
        return this.card != null;
    }
}

