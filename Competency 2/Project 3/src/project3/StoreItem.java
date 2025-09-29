//******************************************************************************
//
//  Developer:     Nathan Bee
//
//  Project #:     Project 3
//
//  File Name:     StoreItem.Java
//
//  Course:        COSC 4302 - Operating Systems
//
//  Due Date:      9/24/2021
//
//  Instructor:    Fred Kumi
//
//  Description:   Creates the item.
//
//******************************************************************************


package project3;

import java.util.Comparator;

public class StoreItem{
    private int ItemNumber;
    private String Description;
    private float Price;
    private int UnitsInInventory;
    private boolean isInStock;
    private int pendingPurchases;




    public StoreItem(int itemNumber, String description, int unitsInInventory, float price) {
        ItemNumber = itemNumber;
        Description = description;
        UnitsInInventory = unitsInInventory;
        Price = price;
        pendingPurchases = 0;
        isInStock = UnitsInInventory > pendingPurchases;

    }

    @Override
    public String toString(){


        return  "\nItem Number:      " + ItemNumber +
                "\nDescription:      " + Description +
                "\nPrice:            " + Price +
                "\nUnitsInInventory: " + UnitsInInventory;

    }

    // basic getter
    public int getItemNumber() {
        return ItemNumber;
    }
    // basic getter
    public String getDescription() {
        return Description;
    }
    // basic getter
    public int getUnitsInInventory() {
        return UnitsInInventory;
    }
    // Takes an integer and tests to see if it is more than the items available
    public boolean getAvailable(int intent) {return intent > (UnitsInInventory - pendingPurchases);}

    //Increases the pending purchases, putting the stock lower
    public void sellItem() {
        ++pendingPurchases; //decrement the item's amount in inventory;
        isInStock = UnitsInInventory > pendingPurchases;
    }

    // clears pending purchases
    public void returnItem() {
        pendingPurchases = 0;
        isInStock = UnitsInInventory > pendingPurchases;
    }
    //basic getter
	public boolean inStock(){
        return isInStock;
	}
    //basic getter
    public float getPrice() {
        return Price;
    }


}