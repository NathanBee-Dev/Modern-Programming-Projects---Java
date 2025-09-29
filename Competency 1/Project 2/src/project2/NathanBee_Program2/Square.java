//******************************************************************************
//
//  Developer:     Nathan Bee
//
//  Project #:     Project 2
//
//  File Name:     Square.java
//
//  Course:        COSC 4301 - Modern Programming
//
//  Due Date:      9/17/2021
//
//  Instructor:    Fred Kumi
//
//  Description:   Defines a Square.
//
//******************************************************************************

package project2;

public class Square extends TwoDimensionalShape{
	private  double length;

    public Square(double length) {
        this.length = length;
    }
	
   //***************************************************************
   //
   //  Method:       getArea
   // 
   //  Description:  Calculates and returns the area of the shape
   //
   //  Parameters:   N/A
   //
   //  Returns:      Area as a double 
   //
   //**************************************************************
       @Override
    public double getArea() {
        return (length * length);
    }

}
