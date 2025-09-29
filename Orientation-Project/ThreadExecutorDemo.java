//********************************************************************
//
//  Author:        Instructor
//
//  Project #:     N/A
//
//  File Name:     ThreadExecutorDemoOne.java
//
//  Course:        COSC 4301 Modern Programming
//
//  Due Date:      12/12/2021
//
//  Instructor:    Fred Kumi 
//
//  Chapter:       N/A
//
//  Description:   Thread executor code that displays the number of 
//                 CPU cores.
//
//                 You are allowed to modify only line 88. If you modify
//                 any other part of this program, you will NOT receive
//                 credit for the Orientation Project.
//
//********************************************************************

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ThreadExecutorDemo
{
    //***************************************************************
    //
    //  Method:       main
    // 
    //  Description:  The main method of the project
    //
    //  Parameters:   String array
    //
    //  Returns:      N/A 
    //
    //**************************************************************
	public static void main(String[] args)
	{
		// Create an object of the main class and use it to call
		// the non-static developerInfo method
		ThreadExecutorDemo obj = new ThreadExecutorDemo();
		obj.developerInfo();
		
		// Get count of available cores
		int coreCount = Runtime.getRuntime().availableProcessors();
		
		System.out.println("Your system has " + coreCount + " processors\n");
		ExecutorService executorService = Executors.newFixedThreadPool(coreCount);
		
		// Submit tasks for execution
		for (int count = 1; count <= coreCount; count++) 
		{
			executorService.execute(new RunnableDemo());
		}
		
        executorService.shutdown();
        
        try {
            // wait 1 minute for both writers to finish executing
            boolean tasksEnded =                                     
               executorService.awaitTermination(1, TimeUnit.MINUTES);
        }
        catch (InterruptedException ex) {
           ex.printStackTrace();
        }

	} // End of the main method
	
	//***************************************************************
    //
    //  Method:       developerInfo (Non Static)
    // 
    //  Description:  The developer information method of the program
    //
    //  Parameters:   None
    //
    //  Returns:      N/A 
    //
    //**************************************************************
    public void developerInfo()
    {
       System.out.println("Name:    Nathan Bee");
       System.out.println("Course:  COSC 4301 Modern Programming");
       System.out.println("Project: Orientation Demo One\n");

    } // End of the developerInfo method
}

