//******************************************************************************
//
//  Developer:     Nathan Bee
//
//  Project #:     Project 6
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
//                      to return stats about it, only now with multiple threads! cooool.
//
//******************************************************************************
package project6;

import java.net.*;
import java.io.*;
import java.util.*;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;
import java.util.stream.Collectors;

public class PrimeServer {
    static Integer processedListSum = 0;
    static Double processedListMean = 0.0;
    static Double processedListStandardDev = 0.0;
    static ArrayList<Integer> primeNumberList = new ArrayList<>();
    static int listStart = 0;
    static int listEnd = 0;
    static boolean isNotEmpty;
    static String serverMessage = "";
    static boolean isLocked;
    static int threadTurn;


    createList              task1 = new createList();
    createSum               task2 = new createSum();
    createMean              task3 = new createMean();
    createStandardDev       task4 = new createStandardDev();
    createListStatistics    task5 = new createListStatistics();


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

    public void OpenSocket() {
        try {
            ServerSocket sock = new ServerSocket(4301);
            //String serverMessage;

            /* now listen for connections */
            while (true) {
                Socket client = sock.accept();
                print("Connection Made");
                InputStream in = client.getInputStream();
                PrintWriter pout = new
                        PrintWriter(client.getOutputStream(), true);
                boolean keepOpen = true;
                while (keepOpen) {


                    BufferedReader bin = new
                            BufferedReader(new InputStreamReader(in));
                    /* read the Response from the socket */
                    String clientMessage = bin.readLine();
                    print("Input Got!");
                    try {
                        if (clientMessage.equalsIgnoreCase("bye")) {
                            serverMessage = "Connection Terminated";
                            keepOpen = false;
                            isLocked = false;
                            threadTurn = 6;
                        } else {
                            //Create a "list" of the two integers that the client sent.
                            ArrayList<Integer> IntList = messageToList(clientMessage);

                            //Call a method that processes this data.
                            processList(IntList);

                        }
                        /* Write out servermessage, turn 6*/
                        while (isLocked || threadTurn != 6) {/* Wait */}
                        isLocked = true;
                        pout.println(serverMessage);
                        pout.println("fullStop");
                    } catch (InputMismatchException | NumberFormatException e) {
                        pout.println("Given data is invalid. The error was: " + e + "\n");
                        pout.println("fullStop");
                    }
                }
                /* close the socket and resume */
                /* listening for connections */
                client.close();
                print("Connection Closed");
            }
        } catch (IOException ioe) {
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
        ArrayList<Integer> numList = (ArrayList<Integer>) Arrays.stream(numArray).boxed().collect(Collectors.toList());
        ;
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

    private void processList(ArrayList<Integer> numList) {
        String returnMessage = "";
        if (numList.size() != 2) {
            returnMessage = "Invalid Input. 2 Integers not given.\n";
        } else if (numList.get(0) >= numList.get(1)) {
            returnMessage = "The first integer must be less than the second.\n";
        } else if (numList.get(0) <= 0 || numList.get(1) <= 0) {
            returnMessage = "All the integers must be greater than zero.\n";
        } else {
            //returnMessage = listStatistics(numList);

            //Set the start and end values:
            listStart = numList.get(0);
            listEnd = numList.get(1);
            primeNumberThreads();

        }

        if (!returnMessage.isEmpty()){
            serverMessage = returnMessage;
            isLocked = false;
            threadTurn = 6;
        }

    }







    //A void function that uses the Executor Framework
    void primeNumberThreads(){
        int coreCount = Runtime.getRuntime().availableProcessors();
        ExecutorService executorService = Executors.newFixedThreadPool(coreCount);

        isLocked = false;
        threadTurn = 1;

        executorService.execute(task1);
        executorService.execute(task2);
        executorService.execute(task3);
        executorService.execute(task4);
        executorService.execute(task5);

        executorService.shutdown();

    }




    // A runnable class that forms the basis of the thread that creates the list of prime numbers.
    class createList implements Runnable {

        @Override
        public void run() {
            while (isLocked || threadTurn != 1) {/* Wait */}
            isLocked = true;

            PrimeTest primeTest = new PrimeTest();

            primeNumberList.clear();
            int i = listStart;
            int j = listEnd;
            while (i < j) {
                if (primeTest.isPrime(i)) {
                    primeNumberList.add(i);
                }
                ++i;
            }

            isNotEmpty = (primeNumberList.size() != 0) ? true : false;

            isLocked = false;
            threadTurn = 2;
        }
    }




    // A runnable class that forms the basis of the thread that creates a sum of the prime numbers.
    class createSum implements Runnable {

        @Override
        public void run() {
            while (isLocked || threadTurn != 2) {/* Wait */}
            isLocked = true;
            if (isNotEmpty)
                primeNumberList.forEach(item -> processedListSum += item);
            isLocked = false;
            threadTurn = 3;
        }
    }




    // A runnable class that forms the basis of the thread that simply processes the mean of the available numbers.
    class createMean implements Runnable {

        @Override
        public void run() {
            while (isLocked || threadTurn != 3) {/* Wait */}
            isLocked = true;
            if (isNotEmpty)
                processedListMean = (double)processedListSum/(double)primeNumberList.size();
            isLocked = false;
            threadTurn = 4;
        }
    }




    // A runnable class that forms the basis of the thread that calculates the standard deviation of the list.
    class createStandardDev implements Runnable {

        @Override
        public void run() {
            while (isLocked || threadTurn != 4) {/* Wait */}
            isLocked = true;

            for (Integer num : primeNumberList)   // Calculate the Standard deviation
            {
                processedListStandardDev += Math.pow(num - processedListMean, 2);
            } // Loop Action
            processedListStandardDev = Math.sqrt(processedListStandardDev / primeNumberList.size()); // Post-Loop Action
            isLocked = false;
            threadTurn = 5;
        }
    }



    //Void Function that places the proper statistics in a string format.
    class createListStatistics implements Runnable {
        @Override
        public void run() {
            while (isLocked || threadTurn != 5) {/* Wait */}
            isLocked = true;
            if (isNotEmpty) {
                serverMessage = "\nThe List of Primes between your numbers is: \n" + primeNumberList.toString() + "\n"; //Sum of numbers
                serverMessage += "The Calculated Mean (rounded to 4 places) is      : " + Math.ceil(processedListMean * 10000.0) / 10000.0 + "\n"; //Mean of numbers
                serverMessage += "The Standard Deviation (rounded to 4 places) is   : " + Math.ceil(processedListStandardDev * 10000.0) / 10000.0 + "\n"; //Standard deviation

            } else {
                serverMessage = "Error! Based on selection, no prime numbers between "
                        + listStart + " and " + listEnd + " Exist\n";
            }
            isLocked = false;
            threadTurn = 6;
        }
    }


    // Void function that's easier to type out than the whole system print line
    void print(String output) {
        System.out.println(output);
    }






    // Old functions: Anything below this line is unused, from the prior project.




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
        String returnMessage = "";
        PrimeTest primeTest = new PrimeTest();
        int i = numlist.get(0);
        int j = numlist.get(1);
        ArrayList<Integer> quickList = new ArrayList<>();
        int quickSum = 0;
        int quickMean = (i + j) / 2;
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
            {
                quickStand += Math.pow(num - quickMean, 2);
            } // Loop Action
            quickStand = Math.sqrt(quickStand / quickList.size()); // Post-Loop Action

            returnMessage += "\nThe List of Primes between your numbers is: \n" + quickList.toString() + "\n"; //Sum of numbers
            returnMessage += "The Calculated Mean is    : " + quickMean + "\n"; //Mean of numbers
            returnMessage += "The Standard Deviation is : " + quickStand + "\n"; //Standard deviation
        } else {
            returnMessage += "Error! Based on selection, no prime numbers between "
                    + numlist.get(0) + " and " + numlist.get(1) + " Exist\n";
        }
        return returnMessage;
    }
}