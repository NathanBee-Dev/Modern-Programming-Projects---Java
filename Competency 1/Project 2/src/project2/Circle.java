//******************************************************************************
//
//  Developer:     Nathan Bee
//
//  Project #:     Project 2
//
//  File Name:     Circle.java
//
//  Course:        COSC 4301 - Modern Programming
//
//  Due Date:      9/17/2021
//
//  Instructor:    Fred Kumi
//
//  Description:   Defines a Circle.
//
//******************************************************************************

package project2;

public class Circle extends TwoDimensionalShape{
	private double radius;

    public Circle(double radius) {
        super();
        this.radius = radius;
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
        return PI * (radius * radius);
    }


}
