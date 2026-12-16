public class Medicine extends InventoryItem implements StockAlert {


    //Saves medicine name.
    private String name;

    //save medicine qty
    private int quantity;

    //save medicine price
    private double price;



    //constructor for medicince information
    public Medicine(String name, int quantity, double price) {

        // save medicine name
        this.name = name;

        //save medicine qty
        this.quantity = quantity;

        //save medicince price
        this.price = price;

    }

    //Method to show med info
    public void displayMedicine(){
        //show med name
        System.out.println("Medicine Name: " + name);

        //show med qty
        System.out.println("Quantity: " + quantity);

        //show med price
        System.out.println("Price: " + price);
    }

    //Get med name
    public String getName () {


        //return the med name
        return name;

    }

    //method to update med qty
    public void setQuantity(int newQuantity) {

        //save new qty
        this.quantity = newQuantity;

    }

    //method to get med qty
    public int getQuantity() {

        //return current qty
        return quantity;

        }
    //method to get med price
    public double getPrice() {

        //return med price
        return price;





    }

    //check if med stock is low
    @Override
    public void checkStock() {

        //check if qty is below 10
        if (quantity < 10) {

            System.out.println("Low stock warning");

        } else {
            System.out.println("Stock is sufficient");
        }
    }


}
