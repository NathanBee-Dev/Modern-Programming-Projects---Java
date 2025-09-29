//******************************************************************************
//
//  Developer:     Nathan Bee
//
//  Project #:     Project 5
//
//  File Name:     NumberServer.java
//
//  Course:        COSC 4301 - Modern Programming
//
//  Due Date:      10/15/2021
//
//  Instructor:    Fred Kumi
//
//  Description:   Creates a server with port 4031 that processes an integer list
//                      to return stats about it
//
//******************************************************************************
package project5;

import java.net.*;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class PrimeServer
{

    //***************************************************************
    //
    //  Method:       main
    //
    //  Description:  The main method of the program
    //
    //  Parameters:   String array
    //
    //  Returns:      N/A
    //
    //**************************************************************

    public static void main(String[] args) {
        PrimeServer instance = new PrimeServer();
        instance.OpenSocket();
    }


    //***************************************************************
    //
    //  Method:       OpenSocket
    //
    //  Description:  Opens a Socket, that returns a Quote to connecting clients.
    //
    //  Parameters:   N/A
    //
    //  Returns:      N/A
    //
    //**************************************************************

    public void OpenSocket(){
        try {
            ServerSocket sock = new ServerSocket(4301);
            String serverMessage;

            /* now listen for connections */
            while (true) {
                Socket client = sock.accept();
                print("Connection Made");
                InputStream in = client.getInputStream();
                PrintWriter pout = new
                        PrintWriter(client.getOutputStream(), true);
                boolean keepOpen = true;
                while(keepOpen) {


                    BufferedReader bin = new
                            BufferedReader(new InputStreamReader(in));
                    /* read the Response from the socket */
                    String clientMessage = bin.readLine();
                    print("Input Got!");
                    try {
                        if (clientMessage.equalsIgnoreCase("bye"))
                        {
                            serverMessage = "Connection Terminated";
                            keepOpen = false;
                        }
                        else
                        {
                            ArrayList<Integer>  IntList = messageToList(clientMessage);
                            serverMessage = processList(IntList);

                            /* write the Quote to the socket */
                            //pout.println(grabQuote());
                        }
                        /* Write out servermessage*/
                        pout.println(serverMessage);
                        pout.println("fullStop");
                    } catch (InputMismatchException | NumberFormatException e){
                        pout.println("Given data is invalid. The error was: " + e + "\n");
                        pout.println("fullStop");
                    }
                }
                /* close the socket and resume */
                /* listening for connections */
                client.close();
                print("Connection Closed");
            }
        }
        catch (IOException ioe) {
            System.err.println(ioe);
        }

    }


    //***************************************************************
    //
    //  Method:       messageToList
    //
    //  Description:  takes a string and returns a trimmed string arraylist
    //
    //  Parameters:   String
    //
    //  Returns:      String ArrayList
    //
    //**************************************************************

    private ArrayList<Integer> messageToList(String message) throws NumberFormatException {
        int numArray[] = Arrays.stream(message.split("[\\s,]+")).mapToInt(Integer::parseInt).toArray();
        ArrayList<Integer> numList  = (ArrayList<Integer>) Arrays.stream(numArray).boxed().collect(Collectors.toList());;
        return numList;
    }


    //***************************************************************
    //
    //  Method:       processList
    //
    //  Description:  takes the active arraylist and returns a string for the right value, or an
    //                 error message.
    //
    //  Parameters:   Integer ArrayList
    //
    //  Returns:      String
    //
    //**************************************************************

    private String processList(ArrayList<Integer> numList) {
        String returnMessage;
        if (numList.size() != 2){
            returnMessage = "Invalid Input. 2 Integers not given.";
        }
        else if (numList.get(0) >= numList.get(1)){
            returnMessage = "The first integer must be less than the second";
        }
        else if(numList.get(0) <= 0 || numList.get(1) <= 0)
        {
            returnMessage = "All the integers must be greater than zero";
        } else {
            returnMessage = listStatistics(numList);
        }


        return returnMessage;
    }



    //***************************************************************
    //
    //  Method:       listStatistics()
    //
    //  Description:  Creates a message that returns the statistics for the items given
    //
    //  Parameters:   ArrayList of Integers
    //
    //  Returns:      String
    //
    //**************************************************************

    private String listStatistics(ArrayList<Integer> numlist) {
        String returnMessage ="";
        PrimeTest primeTest = new PrimeTest();
        int i = numlist.get(0);
        int j = numlist.get(1);
        ArrayList<Integer> quickList = new ArrayList<>();
        int quickSum = 0;
        int quickMean = (i+j)/2;
        double quickStand = 0;
        ++i;  //Make sure only odd numbers between are selected.
        while (i < j) {
            if (primeTest.isPrime(i)) {
                quickList.add(i);
                quickSum += i; // Calculate Sum
            }
            ++i;
        }






        if (!quickList.isEmpty()) {
            quickMean = quickSum / quickList.size();  // Calculate the mean

            for (Integer num : quickList)   // Calculate the Standard deviation
            {quickStand += Math.pow(num - quickMean, 2);} // Loop Action
            quickStand = Math.sqrt(quickStand/quickList.size()); // Post-Loop Action

            returnMessage += "\nThe List of Primes between your numbers is: \n" + quickList.toString() + "\n"; //Sum of numbers
            returnMessage +=   "The Calculated Mean is    : " + quickMean  + "\n"; //Mean of numbers
            returnMessage +=   "The Standard Deviation is : " + quickStand + "\n"; //Standard deviation
        } else {
            returnMessage += "Error! Based on selection, no prime numbers between "
                    + numlist.get(0)+ " and " + numlist.get(1) + " Exist\n";
        }
        return returnMessage;
    }



    // Void function that's easier to type out than the whole system print line
    void print(String output) {
        System.out.println(output);
    }
}