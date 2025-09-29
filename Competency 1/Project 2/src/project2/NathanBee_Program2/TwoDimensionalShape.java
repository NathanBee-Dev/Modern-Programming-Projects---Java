//******************************************************************************
//
//  Developer:     Nathan Bee
//
//  Project #:     Project 2
//
//  File Name:     TwoDimensionalShape.java
//
//  Course:        COSC 4301 - Modern Programming
//
//  Due Date:      9/17/2021
//
//  Instructor:    Fred Kumi
//
//  Description:   Abstract Class under Shape, that defines the toString override for each 2D shape.
//
//******************************************************************************

package project2;

public abstract class TwoDimensionalShape extends Shape {

    //***************************************************************
    //
    //  Method:       toString
    //
    //  Description:  Overrides the default toString method,
    //				  returning desired info.
    //
    //  Parameters:   N/A
    //
    //  Returns:      Class/Instance information as String
    //
    //**************************************************************
    @Override
    public String toString() {
        String outString =
                "Shape:       " + super.getClass().getSimpleName() + "\n";
        outString +=
                "Dimension:   " + this.getClass().getSuperclass().getSimpleName().replaceAll("Shape$*?", "").replaceAll("Two$*?", "Two-") + "\n";
        outString +=
                String.format(
                "Area:        %.2f\n", getArea());
        return outString;
    }
}