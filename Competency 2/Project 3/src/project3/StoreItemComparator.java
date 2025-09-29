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
//  Description:   Custom Compare function to sort Item Lists by description
//
//******************************************************************************
package project3;

import java.util.Comparator;
import java.util.SortedMap;

public class StoreItemComparator implements Comparator<StoreItem> {


    @Override
    public int compare(StoreItem item1,StoreItem item2){
        return item1.getDescription().compareTo(item2.getDescription());
    }

}
