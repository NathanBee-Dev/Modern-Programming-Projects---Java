//******************************************************************************
//
//  Developer:     Nathan Bee
//
//  Project #:     Project 4
//
//  File Name:     NumberServer.java
//
//  Course:        COSC 4301 - Modern Programming
//
//  Due Date:      10/1/2021
//
//  Instructor:    Fred Kumi
//
//  Description:   Creates a server with port 4031 that processes an integer list
//                      to return stats about it
//
//******************************************************************************
package project4;

import java.math.MathContext;
import java.net.*;
import java.io.*;
import java.security.SecureRandom;
import java.util.*;
import java.util.stream.Collectors;

public class NumberServer
{
    /*   This is the main array that supplies the server's quotes.    */
    private static String[] quoteArray = {
            "Buy Low and Sell High",
            "Eat Your Vegetables",
            "Good Fences Make Good Neighbors",
            "Never Underestimate Your Competition",
            "A Clean Camp is a Happy Camp",
            "Write tests before writing code.",
            "Do no evil."};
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
        NumberServer instance = new NumberServer();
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
                        pout.println("Given data is invalid. The error was: " + e);
                    }
                }
                /* close the socket and resume */
                /* listening for connections */
                client.close();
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


    /////////////////////////////////////////////

    private String processList(ArrayList<Integer> numList) {
        String returnMessage;
        if (numList.size() != 3){
            returnMessage = "Invalid Input. 3 Integers not given.";
        }
        else if (numList.get(0) >= numList.get(1)){
            returnMessage = "The first integer must be less than the second";
        }
        else if (numList.get(2) != 1 && numList.get(2) != 2){
            returnMessage = "The third integer must be 1 or 2";
        }
        else if(numList.get(0) <= 0 || numList.get(1) <= 0 || numList.get(2) <= 0)
        {
            returnMessage = "All the integers must be greater than zero";
        } else {
            returnMessage = listStatistics(numList);
        }


        return returnMessage;
    }



    //***************************************************************
    //
    //  Method:       toNumList
    //
    //  Description:  Take a String ArrayList and return an Integer Arraylist
    //
    //  Parameters:   N/A
    //
    //  Returns:      N/A
    //
    //**************************************************************

    private ArrayList<Integer> toNumList(ArrayList<String> strList) {
        ArrayList<Integer> numList = new ArrayList<>();
        try{
            strList.forEach(string -> numList.add(Integer.parseInt(string)));
        } catch (NumberFormatException e) {

        }
        return numList;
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
        int i = numlist.get(0);
        int j = numlist.get(1);
        ArrayList<Integer> quickList = new ArrayList<>();
        int quickSum = 0;
        int quickMean = (i+j)/2;
        double quickStand = 0;
        if (numlist.get(2) == 1) {
            i = (i%2 != 0) ? i+2 : i+1;  //Make sure only odd numbers between are selected.
            while (i < j) {
                if (i % 2 != 0) {
                    quickList.add(i);
                    quickSum += i; // Calculate Sum
                }
                ++i;
            }
        } else {
            i = (i%2 == 0) ? i+2 : i+1; //Make sure only even numbers between are selected.
            while (i<j){
                if (i%2 == 0){
                    quickList.add(i);
                    quickSum += i; // Calculate Sum
                }
                ++i;
            }

        }





        if (!quickList.isEmpty()) {
            quickMean = quickSum / quickList.size();  // Calculate the mean

            for (Integer num : quickList)   // Calculate the Standard deviation
            {quickStand += Math.pow(num - quickMean, 2);} // Loop Action
            quickStand = Math.sqrt(quickStand/quickList.size()); // Post-Loop Action

            returnMessage += "\nThe Calculated Sum is     : " + quickSum + "\n"; //Sum of numbers
            returnMessage +=   "The Calculated Mean is    : " + quickMean  + "\n"; //Mean of numbers
            returnMessage +=   "The Standard Deviation is : " + quickStand + "\n"; //Standard deviation
        } else {
            returnMessage += "Error! Based on selection (odd/even) No valid integers between "
                    + numlist.get(0)+ " and " + numlist.get(1) + " Exist\n";
        }
        return returnMessage;
    }



    // Void function that's easier to type out than the whole system print line
    void print(String output) {
        System.out.println(output);
    }
}