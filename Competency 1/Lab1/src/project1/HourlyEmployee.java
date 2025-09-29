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

public class HourlyEmployee extends Employee{
    private double wage;
    private int hours;

    public HourlyEmployee(String firstName, String lastName, String socialSecurityNumber, double wage, int hours) {
    super(firstName, lastName, socialSecurityNumber);
    this.wage = wage;
    this.hours = hours;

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
        double overtime = ((hours - 40) * 1.5);
        double earnings;

        if (overtime > 0)
        {
            earnings = ((40 * wage) + (overtime * wage));
        }
        else
        {
            earnings = hours * wage;
        }
        return earnings;
    }
}