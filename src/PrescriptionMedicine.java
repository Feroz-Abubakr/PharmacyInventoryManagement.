public class PrescriptionMedicine extends Medicine {

    //constructor for prescription medicine
    public PrescriptionMedicine(String name, int quantity, double price) {

        //send info to med constructor
        super(name, quantity, price);

    }

    //change how prescription med info is shown
    @Override
    public void displayMedicine() {

        //show info from parent class
        super.displayMedicine();

        //show additional info
        System.out.println("Prescription Required: Yes");

    }
}