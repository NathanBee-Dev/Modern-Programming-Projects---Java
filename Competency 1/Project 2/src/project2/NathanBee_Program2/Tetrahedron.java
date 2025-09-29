//******************************************************************************
//
//  Developer:     Nathan Bee
//
//  Project #:     Project 2
//
//  File Name:     Tetrahedron.java
//
//  Course:        COSC 4301 - Modern Programming
//
//  Due Date:      9/17/2021
//
//  Instructor:    Fred Kumi
//
//  Description:   Defines a Tetrahedron.
//
//******************************************************************************

package project2;


public class Tetrahedron extends ThreeDimensionalShape{
	private double edge;
    public Tetrahedron(double edge) {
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
        return Math.sqrt(3) * (edge * edge);}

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
        return (edge * edge * edge) / ( 6 * Math.sqrt(2));
    }


}
