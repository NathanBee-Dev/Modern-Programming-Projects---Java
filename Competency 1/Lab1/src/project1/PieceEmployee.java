//********************************************************************
//
//  Developer:            Nathan Bee
//
//  Program #:            One
//
//  File Name:            SalariedEmployee.java
//
//  Course:               COSC 4301 Modern Programming
//
//  Due Date:             9/10/2021
//
//  Instructor:           Fred Kumi
//
//  Description:
//     For Employees who are paid a fixed weekly salary, this class should contain
//     a private weeklySalary instance variable, and should implement method earnings
//     to return the weeklySalary.
//
//
//********************************************************************
package project1;


public class PieceEmployee extends Employee {
    private double wage;
    private int pieces;

    public PieceEmployee(String firstName, String lastName, String socialSecurityNumber, double wage, int pieces){
        super(firstName, lastName, socialSecurityNumber);
        this.wage = wage;
        this.pieces = pieces;
    }


    //***************************************************************
    //
    //  Method:       earnings
    //
    //  Description:  Return the salary/wages of the employee, calculated as necessary
    //
    //  Parameters:   N/A
    //
    //  Returns:      Earned wage as double
    //
    //**************************************************************
    @Override
    public double earnings() {
        return (pieces * wage);
    }
}
