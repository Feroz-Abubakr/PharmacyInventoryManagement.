public class StockCheckThread extends Thread {

    //save med to check
    private Medicine medicine;

    //Constructor
    public StockCheckThread(Medicine medicine) {

        this.medicine = medicine;

    }

    //task performed by thread

    @Override

    public void run() {

        //show med name
        System.out.println(("Checking stock for: " + medicine.getName()));

        //check med stock
        medicine.checkStock();
    }
}