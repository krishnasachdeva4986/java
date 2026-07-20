package assignment1.ucampus;

public class Ucampus2 {
    int itemID;
    String itemName;
    double price;
    
    // Static variables
    static String cafeteriaName = "UCampus Cafeteria";
    static double serviceCharge = 10.0;
    static int totalFoodItems = 0;

    void addFoodItem(int id, String name, double price)
    {
        this.itemID = id;
        this.itemName = name;
        this.price = price;
        totalFoodItems++;
    }

    double calculateFinalPrice()
    {
        return price + (price * serviceCharge/100);
    }

    void displayItemDetails() {
        System.out.println("Item ID: " + itemID);
        System.out.println("Item Name: " + itemName);
        System.out.println("Original Price: ₹" + price);
        System.out.println("Final Price: ₹" + calculateFinalPrice());
        System.out.println();
    }

     static void changeServiceCharge(double newCharge) {
        serviceCharge = newCharge;
    }

    static void displayCafeteriaDetails() {
        System.out.println("Cafeteria Name: " + cafeteriaName);
        System.out.println("Current Service Charge: " + serviceCharge + "%");
        System.out.println("Total Food Items: " + totalFoodItems);
        System.out.println();
    }

    public static void main(String[] args) {

        Ucampus2 item1 = new Ucampus2();
        Ucampus2 item2 = new Ucampus2();
        Ucampus2 item3 = new Ucampus2();

        item1.addFoodItem(101, "Veg Sandwich", 80);
        item2.addFoodItem(102, "Cold Coffee", 120);
        item3.addFoodItem(103, "Paneer Wrap", 150);

        Ucampus2.displayCafeteriaDetails();

        item1.displayItemDetails();
        item2.displayItemDetails();
        item3.displayItemDetails();

        Ucampus2.changeServiceCharge(15);

        System.out.println("After Updating Service Charge\n");

        item1.displayItemDetails();
        item2.displayItemDetails();
        item3.displayItemDetails();
    }
}