import java.util.Scanner;

import java.util.ArrayList;

//used to write info into file
import java.io.FileWriter;

//used to handle file errors
import java.io.IOException;

//used to read info from a file
import java.io.FileReader;

//used to read a file line by line
import java.io.BufferedReader;



public class Main {


    public static void main(String[] args) {

        //to create scanner to read user input...
        Scanner sc = new Scanner(System.in);

        //Create first medicine object
        Medicine medicine1 = new Medicine("Paracetamol", 100, 25.50);


        //To create a list to add many medicines...
        ArrayList<Medicine> medicines = new ArrayList<>();

        //Add my first medicine to list
        medicines.add(medicine1);

        //create my 2nd medicine obj
        Medicine medicine2 = new Medicine("Parol", 50, 40.00);
        //Add 2nd med to my list..
        medicines.add(medicine2);

        //create a prescription medi
        Medicine medicine3 = new PrescriptionMedicine("Omez", 30, 75.00);

        //add prescription med to my list
        medicines.add(medicine3);

        //create a thread to check Omez stock
        StockCheckThread stockThread = new StockCheckThread(medicine3);

        //start thread
        stockThread.start();


        //reads medicine from my saved file
        try (BufferedReader reader = new BufferedReader(new FileReader("medicines.txt"))) {

            //save one line from file.
            String line;

            //read file line by line
            while ((line = reader.readLine()) != null) {

                //show each saved line
                System.out.println("File data: " + line);
            }

        } catch (IOException e) {

            //show message if file can't be read
            System.out.println("Could not read medicine file: " + e.getMessage());
        }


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
                    // ask user to enter med name
                    System.out.print("Enter medicine name: ");

                    // read med name.
                    sc.nextLine();
                    String name = sc.nextLine();

                    //ask med qty
                    System.out.println("Enter quantity: ");

                    int quantity = sc.nextInt();

                    //ask med price
                    System.out.print("Enter price; ");
                    double price = sc.nextDouble();

                    //create a new md obj
                    Medicine newMedicine = new Medicine(name, quantity, price);

                    //add med to my list
                    medicines.add(newMedicine);

                    //confirm if med is added
                    System.out.println("Medicine added successfully");



                    break;

                case 2:
                    //show all medicine saved in our list
                    for (Medicine med : medicines) {

                        // show each med info
                        med.displayMedicine();

                        //check med stock
                        med.checkStock();
                    }
                    break;
                case 3:
                   //ask user to enter med name
                    System.out.print("Enter medicine name to search: ");

                    //deletes the previous enter key
                    sc.nextLine();

                    //read med name
                    String searchName = sc.nextLine();


                    //at first assume med not found
                    boolean found = false;

                    //check med in my list
                    for (Medicine med : medicines) {

                        //compare med names
                        if (med.getName().equalsIgnoreCase(searchName)) {

                            //show med info
                            med.displayMedicine();

                            //check med stock using my interface
                            med.checkStock();

                            //med is found
                            found = true;

                        }


                    }
                    //show message if med not found
                    if (!found) {
                        System.out.println("Medicine not found");
                    }
                    break;
                case 4:
                    //ask user which med to update
                    System.out.print("Enter medicine name: ");

                    //cealr previous enter key

                    sc.nextLine();

                    //read ed name
                    String updateName = sc.nextLine().trim();

                    //ask for new qty
                    System.out.print("Enter new quantity: ");

                    int newQuantity = sc.nextInt();

                    //check if qty is correct
                    if (newQuantity < 0) {
                        System.out.println("Quantity cannot be negative.");

                        break;

                    }

                    //suppose medicine is not found
                    boolean updated = false;

                    //seach med in my list
                    for (Medicine med : medicines) {

                        //compare med names
                        if (med.getName().equalsIgnoreCase(updateName)) {

                            //update med qty
                            med.setQuantity(newQuantity);

                            //confirm update
                            System.out.println("Stock updated successfully");

                            updated = true;

                            break;

                        }
                    }

                    //show message if med is missing
                    if (!updated) {
                        System.out.println("Medicine not found");

                    }

                    break;




                case 5:
                    //ask which med to check
                    System.out.print("Enter medicine name: ");


                    //clear previous enter key
                    sc.nextLine();

                    //read med name
                    String plannerName = sc.nextLine();

                    //suppose med is not found
                    boolean plannerFound = false;

                    //seach med in my list
                    for (Medicine med : medicines) {

                        if (med.getName().equalsIgnoreCase(plannerName)) {
                            plannerFound = true;

                            //how many unit sold weekly
                            System.out.print("Enter expected weekly sales: ");
                            int weeklySales = sc.nextInt();

                            //check weekly sales
                            if (weeklySales <=0) {
                                System.out.println("Weekly sales should be bigger than zero.");

                            } else {

                                //calculate how many weeks stock will last
                                double weeksleft = (double) med.getQuantity() / weeklySales;

                                //calcualte how much to buy for 4 weeks...
                                int toBuy = (weeklySales * 4) - med.getQuantity();

                                //dont suggest a negative purchase
                                if (toBuy <0) {
                                    toBuy = 0;

                                }
                                //show results
                                System.out.printf("Stock will last: %.1f weeks%n",  weeksleft);
                                System.out.println("Suggested purchase: " + toBuy + " units");

                            }
                            break;
                        }
                    }

                    //show message if med is missing
                    if (!plannerFound) {
                        System.out.println("Medicine not found");
                    }

                    break;



                case 0:
                    System.out.println("Exiting program");
                    break;

                default:
                    System.out.println("Invalid choice");


            }//continue until the user enters 0.


        } while (choice != 0);
        //close the scanner

    //save med when user exits
    try (FileWriter writer = new FileWriter("medicines.txt")) {

        //go through all medicines...
        for (Medicine med : medicines) {

          //suppose it is a normal med
            String type = "Normal";

            //check if it is a prescription med
            if (med instanceof PrescriptionMedicine) {

                type = "Prescription";

            }

            //save med name, type, qty and price
            writer.write(type + "," +
                    med.getName() + "," +
                    med.getQuantity() + "," +
                    med.getPrice() + "\n");

        }

        System.out.println("Medicines saved successfully");

    } catch (IOException e) {

        //show an error if saving fails
        System.out.println("Error saving medicines: " + e.getMessage());
    }

        sc.close();
    }

}