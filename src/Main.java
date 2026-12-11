import java.util.Scanner;

public class Main {


    public static void main(String[] args) {

        //to create scanner to read user input...
        Scanner sc = new Scanner(System.in);

        //Create first medicine object
        Medicine medicine1 = new Medicine("Paracetamol", 100, 25.50);

        //show the info of our first med
        medicine1.displayMedicine();



        //Save the users menu choice
        int choice;

        //It will repeat the menu until the user chooses exit...
        do {


            //Show the app title...
            System.out.println("===== PHARMACY INVENTORY MANAGEMENT =====");


            //Show the avaialble options
            System.out.println("1. Add Medicine");
            System.out.println("2. View Medicines");
            System.out.println("3. Search Medicine");
            System.out.println("4. Update Stock");
            System.out.println("5. Stock Planner");
            System.out.println("0. Exit");


            //It will ask the user for selecting an option
            System.out.println("Enter your choice: ");

            //It will read the number which is entered by the user.
            choice = sc.nextInt();

            //show the selected option...
            switch (choice) {

                case 1:
                    System.out.println("Add Medicine selected");
                    break;

                case 2:
                    System.out.println("View Medicines selected");
                    break;
                case 3:
                    System.out.println("Search Medicine selected");
                    break;
                case 4:
                    System.out.println("Update Stock selected");
                    break;

                case 5:
                    System.out.println("Stock Planner selected");
                    break;
                case 0:
                    System.out.println("Exiting program");
                    break;

                default:
                    System.out.println("Invalid choice");


            }//continue until the user enters 0.


        } while (choice != 0);
        //close the scanner

        sc.close();
    }
}