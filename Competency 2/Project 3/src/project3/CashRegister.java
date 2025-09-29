//******************************************************************************
//
//  Developer:     Nathan Bee
//
//  Project #:     Project 3
//
//  File Name:     CashRegister.java
//
//  Course:        COSC 4301 - Modern Programming
//
//  Due Date:      9/24/2021
//
//  Instructor:    Fred Kumi
//
//  Description:   Creates a Cash Register and facilitates interactions with a
//                  shopping cart, as well as printing out a recpiept.
//
//******************************************************************************

package project3;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

public class CashRegister extends TestProject3{
    ArrayList<StoreItem> cart = new ArrayList<StoreItem>();
    ArrayList<String> purchaseMenu = new ArrayList<String>();
    ArrayList<StoreItem> Inventory = new ArrayList<StoreItem>();
    StoreItemComparator itemSort = new StoreItemComparator();
    String Cashier;

    //Set the current Cashier to be random;
    CashRegister(ArrayList<String> CashierList, ArrayList<StoreItem> Inventory){
        this.Cashier = CashierList.get((int)(Math.random() * CashierList.size()));
        this.Inventory =  Inventory;
    }

    //displayMenu—A method that displays an item menu for the user.
    // The menu should be created from the second column in an Inventory.txt file attached(Item Description).
    public void displayMenu(){
        System.out.println("Available Items: \n");
        int iterator = -1;
        for(StoreItem item : Inventory){
            {
                if (item.inStock()) {
                    System.out.println(++iterator + " - " + item.getDescription());
                }
            }
        }
        ;
    }

    // •purchaseItem—A  method  that  accepts  a StoreItemobject  as  an  argument.
    // Each  time the purchaseItemmethod is called, the StoreItemthat is passed as an argument should be added to the list.
    public void purchaseItem(StoreItem puchasedItem){
        cart.add(puchasedItem);
    }

    // •getTotal—A method that returns the total price of all the StoreItem’s objects stored in the CashRegister’s internal list.
    public float getTotal(){
        float total = 0;
        for ( StoreItem item : cart){
            total += item.getPrice();
        }

        return total;
    }

    // •showItems—A  method  that  displays  data  about  the StoreItem objects  stored  in  the CashRegister object’s internal list.
    // These are the items the user has selected to purchase so far.
    void showItems(){
        int itemcount = 0;
        for(StoreItem item : cart){
            ++itemcount;
            System.out.println(item.toString());
        }
        System.out.println("Total Items at Register: " + itemcount);
    }

    // •clearRegister—A method that clears the CashRegisterobject’s internal list.
    void clearRegister(){
        cart.forEach(item -> item.returnItem());
        cart.clear();
    }

    // •showInventory—A method that displays the snapshot of inventory in the store.
    void showInventory(){
        ItemCollection.forEach(item -> {if (item.inStock()) System.out.println(item.toString());});
    }

    // •checkOut —A method to check out the user.  Include a tax of 8.25% to the total price.
    void checkOut(){
        Collections.sort(cart, itemSort);
        String output = "";
        for (StoreItem storeItem : cart) {
            output += (storeItem.toString());
        }
        output += ("\nSubtotal: " + getTotal() + "\nTaxes: "
                + getTotal()*0.0825
                + "\nTotal: " + getTotal()+getTotal()*0.0825 +"\n");
        System.out.println(output);
        System.out.println("Do you agree? Type \"Yes\" if yes, anything else otherwise.");
        String answer = scanner.nextLine();
        if (answer.equalsIgnoreCase("Yes")){
            try {
                File file = new File("Project3-Output.txt");
                FileWriter writer = new FileWriter(file, true);
                output+= "\n" + LocalDateTime.now();
                output+= "\nYou have been helped by " + Cashier + " today.";
                writer.write(output);
                writer.flush();
                writer.close();
            } catch (IOException e) {
                System.out.println("There was an error creating output file. Check permmissions and run again");
            }
        } else {
            clearRegister();
        }

    }
}
