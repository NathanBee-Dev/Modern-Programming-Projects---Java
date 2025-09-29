//********************************************************************
//
//  Author:        Instructor
//
//  Project #:     N/A
//
//  File Name:     RunnableDemo.java
//
//  Course:        COSC 4301 Modern Programming
//
//  Due Date:      12/12/2021
//
//  Instructor:    Fred Kumi 
//
//  Chapter:       N/A
//
//  Description:   Thread executor code that displays the number
//                 of  CPU cores
//
//********************************************************************

import java.security.SecureRandom;

public class RunnableDemo implements Runnable
{
	private final SecureRandom randomNumbers = new SecureRandom();
	
	@Override
	public void run()
	{
       displayMsg();
	}
	
	//***************************************************************
    //
    //  Method:       displayMsg (Non Static)
    // 
    //  Description:  The developer information method of the program
    //
    //  Parameters:   None
    //
    //  Returns:      N/A 
    //
    //**************************************************************
	public void displayMsg()
	{
		for (int counter = 1; counter <= 3; counter++)
		{
		   System.out.printf("%s wrote message \"%s\" at loop counter %d %n", 
           Thread.currentThread().getName(), getMessage(), counter);
		}
	}
	
	//***************************************************************
    //
    //  Method:       displayMsg (Non Static)
    // 
    //  Description:  The developer information method of the program
    //
    //  Parameters:   None
    //
    //  Returns:      N/A 
    //
    //**************************************************************
	public String getMessage()
	{
		String[] messages = {"Modern Programming is going to be fun!",
		                     "Enjoying the Course Orientation so far!",
							 "Didn\'t get enough of Operating Systems!",
		                     "Java threads are fun to write"};
							 
		return(messages[randomNumbers.nextInt(4)]);
	}
}
