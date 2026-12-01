public class Drink extends Menu_Item{
    public String size;

    public Drink(String name, double price, String size) {
        this.menu_item_id = idCounter++;
        this.menu_item_name = name;
        this.price = price;
        this.size = size;
    }
}
