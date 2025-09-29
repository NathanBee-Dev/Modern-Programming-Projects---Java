//******************************************************************************
//
//  Developer:     Nathan Bee
//
//  Project #:     Project 2
//
//  File Name:     Sphere.java
//
//  Course:        COSC 4301 - Modern Programming
//
//  Due Date:      9/17/2021
//
//  Instructor:    Fred Kumi
//
//  Description:   Defines a Sphere.
//
//******************************************************************************

package project2;



public class Sphere extends ThreeDimensionalShape{

	private double radius;
	
    public Sphere(double radius) {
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
        return (4 * PI * (radius * radius));}

	//***************************************************************
	//
	//  Method:       getVolume
	// 
	//  Description:  Calculates and returns the volume of the shape
	//
	//  Parameters:   N/A
	//
	//  Returns:      Volume as a double 
	//
	//**************************************************************
    @Override
    public double getVolume() {
        return (4.0/3.0 * PI * (radius * radius * radius));
    }


}

