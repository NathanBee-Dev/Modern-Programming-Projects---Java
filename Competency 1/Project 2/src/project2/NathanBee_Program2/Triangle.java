//******************************************************************************
//
//  Developer:     Nathan Bee
//
//  Project #:     Project 2
//
//  File Name:     Triangle.java
//
//  Course:        COSC 4301 - Modern Programming
//
//  Due Date:      9/17/2021
//
//  Instructor:    Fred Kumi
//
//  Description:   Defines a Triangle.
//
//******************************************************************************

package project2;

public class Triangle extends TwoDimensionalShape{
	private double height;
	private double base;

	public Triangle(double base, double height) {
        this.base = base;
		this.height = height;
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
        return 0.5 * (base * height);
    }

}
