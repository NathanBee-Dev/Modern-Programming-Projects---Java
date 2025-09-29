//***************************************************************
//
//  Developer:         <Your full name>
//
//  Program #:         12
//
//  File Name:         Program12.java
//
//  Course:            ITSE 2317 Intermediate Java Programming 
//
//  Due Date:          May 15, 2019
//
//  Instructor:        Fred Kumi 
//
//  Description:
//      <An explanation of what the program is designed to do>
//
//***************************************************************

import java.sql.Connection;

public class ConnectToOracleDBTestApp
{
	// ***************************************************************
	//
	// Method:      main
	//
	// Description: The main method of the program
	//              @param args the arguments
	//              @throws Exception the exception
	//
	// Parameters:  String array
	//
	// Returns:     N/A
	//
	// **************************************************************
	public static void main(String args[])
	{
		Connection connection = null;
		
		try {
			ConnectToOracleDB dbConnect = new ConnectToOracleDB();
			
			dbConnect.loadDrivers();
			connection = dbConnect.connectDriver();
	
		    if (connection != null)
		    {
				System.out.println("\nReceived success connection handle in main TestApp");
				
				dbConnect.closeDBConnection();
		    }
		} catch(Exception exp) {
            System.out.println("Something terrible went wrong");
        }
    }
	
	// ***************************************************************
	//
	// Method:      testDriver
	//
	// Description: The main line routine of the program
	//              @throws Exception the exception
	//
	// Parameters:  None
	//
	// Returns:     N/A
	//
	// **************************************************************
	public Connection connectToDatabase() 
	{
		Connection connection = null;
		
		ConnectToOracleDB dbConnect = new ConnectToOracleDB();
		
		try {
		   dbConnect.loadDrivers();
		   connection = dbConnect.connectDriver();
		}
		catch (Exception exp) {
            System.out.println("Something terrible went wrong");
		}
		
		return connection;
	}
}
