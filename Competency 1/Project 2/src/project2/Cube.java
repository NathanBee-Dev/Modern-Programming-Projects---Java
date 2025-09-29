//******************************************************************************
//
//  Developer:     Nathan Bee
//
//  Project #:     Project 2
//
//  File Name:     Cube.java
//
//  Course:        COSC 4301 - Modern Programming
//
//  Due Date:      9/17/2021
//
//  Instructor:    Fred Kumi
//
//  Description:   Defines a Cube.
//
//******************************************************************************

package project2;

public class Cube extends ThreeDimensionalShape{
	private double edge;
    public Cube(double edge) {
		this.edge = edge;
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
        return (6 * (edge * edge));}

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
        return (edge * edge * edge);
    }


}
