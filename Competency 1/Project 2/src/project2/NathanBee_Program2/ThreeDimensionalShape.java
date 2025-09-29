//******************************************************************************
//
//  Developer:     Nathan Bee
//
//  Project #:     Project 2
//
//  File Name:     ThreeDimensionalShape.java
//
//  Course:        COSC 4301 - Modern Programming
//
//  Due Date:      9/17/2021
//
//  Instructor:    Fred Kumi
//
//  Description:   Abstract Class under Shape, that defines the toString override for each 3D shape.
//
//******************************************************************************

package project2;

public abstract class ThreeDimensionalShape extends Shape{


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
                "Shape:       " + this.getClass().getSimpleName() + "\n";
        outString +=
                "Dimension:   " + super.getClass().getSuperclass().getSimpleName().replaceAll("Shape$*?","").replaceAll("Three$*?","Three-") + "\n";
        outString +=
                String.format(
                "Area:        %.2f\n", getArea());
        outString +=
                String.format(
                "Volume:      %.2f\n", getVolume());
        return outString;
    }

    public abstract double getVolume();


}
