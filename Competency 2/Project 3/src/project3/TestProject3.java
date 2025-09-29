//******************************************************************************
//
//  Developer:     Nathan Bee
//
//  Project #:     Project 3
//
//  File Name:     TestProject3.java
//
//  Course:        COSC 4301 - Modern Programming
//
//  Due Date:      9/17/2021
//
//  Instructor:    Fred Kumi
//
//  Description:   The main class of Project 3, which creates a list of items and
//			 	   cashiers. It also accesses the Cash Register in order to perform
//     		  	   "purchases"
//
//******************************************************************************

package project3;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.nio.file.InvalidPathException;
import java.nio.file.Paths;
import java.util.*;
import java.util.regex.Pattern;


public class TestProject3 {
    static protected  ArrayList<StoreItem> ItemCollection = new ArrayList<StoreItem>();
    static protected ArrayList<String> CashierList = new ArrayList<String>();
    static public String inventoryLocation;
    static public String cashierLocation;
    static public Scanner scanner = new Scanner(System.in);
    static protected boolean sentinelExit = false;
    static final Pattern alphaPattern = Pattern.compile("[A-Za-z]*");

    //Void main method.
    public static void main(String[] args) {
        TestProject3 ProjectInstance = new TestProject3();
        ProjectInstance.developerInfo();
        ProjectInstance.initializeSettings();
        ProjectInstance.userMenu();
        //System.out.println(ProjectInstance.ItemCollection.toString());
        //System.out.println(ProjectInstance.CashierList.toString());
    }


    // Void method with no parameters, takes user input, calls readInventory and readCashier
    private void initializeSettings() {
        boolean isInputValid = false;
        //Take Inventory location and send it as a file to readInventory method
        while(!isInputValid) {
            System.out.println("Enter Valid Inventory File Path: ");
            inventoryLocation = scanner.nextLine();
            try {
                readInventory(new File (inventoryLocation));
                isInputValid = true;

            } catch (InvalidPathException | NullPointerException | FileNotFoundException ex) {
                isInputValid = false;
            }
        }
        //Take Cashier location to create Cashier file and send to readCashier
        isInputValid = false;
        while (!isInputValid){
            System.out.println("Enter Valid Cashier File Path: ");
            cashierLocation = scanner.nextLine();
            try {
                readCashier(new File(cashierLocation));
                isInputValid = true;
            } catch (InvalidPathException | NullPointerException | FileNotFoundException ex) {
                isInputValid = false;
            }
        }
    }


    //Void function takes a File and scans its contents, before passing each line to readItem
    protected void readInventory(File inventoryFile) throws FileNotFoundException {
        Scanner inventoryScanner = new Scanner(inventoryFile);
        while(inventoryScanner.hasNextLine()){
            readItem(inventoryScanner.nextLine());
        }

    }

    //Void method that takes takes Cashier File, and fills the Cashier list.
    private  void readCashier(File cashierFile) throws FileNotFoundException {
        Scanner cashierScanner = new Scanner(cashierFile);
        CashierList.clear();

        while(cashierScanner.hasNextLine()){
            CashierList.add(cashierScanner.nextLine());
        }
    }


    //ReadItem takes a string, parses the attributes of an item, sends to makeItem
    protected void readItem(String readLine){
        Scanner itemLine = new Scanner(readLine);
        try{
            int itemNumber = itemLine.nextInt();
            String itemDescription = itemLine.next();
            while (itemLine.hasNext(Pattern.compile("[A-Za-z]*"))){
                itemDescription += " " + itemLine.next();}
            int unitsInInventory = itemLine.nextInt();
            float price = itemLine.nextFloat();

            makeItem(itemNumber,itemDescription,unitsInInventory,price);
        }
        catch (InputMismatchException e) {
            System.out.println(e + ", the given file(s) do not contain the necessary input. Please try again.");
            initializeSettings();
        }
    }

    //Void method that takes the arguments for a new item, and adds it to the item collection.
    protected void makeItem(int itemNumber, String itemDescription, int unitsInInventory, float price){
        ItemCollection.add(new StoreItem(itemNumber,itemDescription,unitsInInventory,price));
    }

    protected void userMenu() {
        CashRegister register = new CashRegister(CashierList,ItemCollection);
        StoreItem chosenItem;
        System.out.println("Welcome to the store.");
        while (!sentinelExit) {
            System.out.println("\nType a number to add an item to your cart ." +
                    "Type a letter that matches another action you wish to take. Enter a negative number to exit.");
            register.displayMenu();
            System.out.println("S - Show Cash Register\n" + "E - Clear Cash Register\n"
                    + "I  - Show Inventory\n"
                    + "O  - Check Out\n");

            String userInput = scanner.nextLine();
            Scanner parseInput = new Scanner(userInput);
            if (parseInput.hasNextInt()) {
                int number = parseInput.nextInt();
                if (number < 0) {
                    System.out.println("Exit Code given.");
                    sentinelExit = true;
                } else if (number <= ItemCollection.size()) {
                    purchaseLoop(ItemCollection.get(number), register);
                } else {
                    System.out.println("Invalid Input");
                }
            } else {
                String command = parseInput.next().toUpperCase(Locale.ROOT);
                switch (command) {
                    case "S":
                        register.showItems();
                        break;
                    case "E":
                        register.clearRegister();
                        break;
                    case "I":
                        register.showInventory();
                        break;
                    case "O":
                        register.checkOut();
                        break;
                    default:
                        System.out.println("Invalid Input");
                }

            }
        }
    }

    // Void method that takes a chosen item and the active register as parameters. Prompts user to purchase.
    protected void purchaseLoop (StoreItem chosenItem, CashRegister register) {
        int buyCount = 0;
        String buyInput;
        boolean inputValid = false;

        System.out.println("You have chosen: " + chosenItem.getDescription());
        while (!inputValid) {
            System.out.println("How many do you wish to purchase?\n");
            buyInput = scanner.nextLine();
            Scanner buyToScan = new Scanner(buyInput);

            //check if number given
            if (buyToScan.hasNextInt()) {
                buyCount = buyToScan.nextInt();
                //Control statement to validate input
                if (buyCount < 0) {
                    System.out.println("Exit Code given.");
                    sentinelExit = true;
                } else if (chosenItem.inStock() && chosenItem.getAvailable(buyCount)) {
                    System.out.println("Not enough items to purchase. There are only " + chosenItem.getUnitsInInventory() + " Left");
                    //inputValid = false;
                } else {
                    inputValid = true;
                }
            } else {
                System.out.println("Invalid Input.\n");
            }
        }

        System.out.println("You have put " + buyCount + " of that item in your cart.");
        // Loop through the actual purchase
        while (buyCount > 0) {
            register.purchaseItem(chosenItem);
            chosenItem.sellItem();
            --buyCount;
        }

    }

    //Void method that takes no arguments and prints the developerInfo
    public void developerInfo()
    {
        System.out.println("Name:    Nathan Bee");
        System.out.println("Course:  COSC 4301 Modern Programming");
        System.out.println("Project: Two\n");

    }
}
