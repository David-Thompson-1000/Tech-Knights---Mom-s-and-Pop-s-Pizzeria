public class Menu_Item {
    public static int idCounter = 0;
    public int menu_item_id;
    public String menu_item_name;
    public double price;


    public double update_price(double newPrice) {
        this.price = newPrice;
        return this.price;
    }

}
