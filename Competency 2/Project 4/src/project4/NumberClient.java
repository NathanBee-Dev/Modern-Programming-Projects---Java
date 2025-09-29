//******************************************************************************
////
////  Developer:     Nathan Bee
////
////  Project #:     Project 4
////
////  File Name:     NumberClient.java
////
////  Course:        COSC 4301 - Modern Programming
////
////  Due Date:      10/1/2021
////
////  Instructor:    Fred Kumi
////
////  Description:   Creates a client that connects to a server at port 4031
//                          in order to send number lists and recieve stats.
////
////******************************************************************************

package project4;




import java.net.*;
import java.io.*;
import java.util.Scanner;

public class NumberClient {
    Scanner scanner = new Scanner(System.in);
    boolean exitNow = false;

    //***************************************************************
    //
    //  Method:       Main
    //
    //  Description:  the Main method of the Client that starts thing.
    //
    //  Parameters:   String array
    //
    //  Returns:      N/A
    //
    //**************************************************************
    public static void main(String[] args) {
        NumberClient client = new NumberClient();
        client.socketLoop();
    }

    //***************************************************************
    //
    //  Method:       Socket Loop
    //
    //  Description:  Opens a Socket, and that socket sends a list
    //                  and then recieves server messages.
    //
    //  Parameters:   N/A
    //
    //  Returns:      N/A
    //
    //**************************************************************

    private void socketLoop() {
        String input;
        try {
            /* make connection to server socket */
            Socket sock = new Socket("127.0.0.1", 4301);
            PrintWriter pout = new
                    PrintWriter(sock.getOutputStream(), true);

            InputStream in = sock.getInputStream();
            while (!exitNow) {
                input= sendNumbers();
                if (input.equalsIgnoreCase("bye")){
                    exitNow = true;
                    pout.println(input);
                } else {
                    /* Send the numbers to the server. */
                    pout.println(input);
                }


                    BufferedReader bin = new
                            BufferedReader(new InputStreamReader(in));

                    /* read the Response from the socket */
                    String line;
                    while ((line = bin.readLine()) != null) {
                        if(!line.equalsIgnoreCase( "fullStop")) print(line);
                                else break;


                }
                /* close the socket connection*/
            }sock.close();
        } catch (IOException ioe) {
            System.err.println(ioe);
        }
    }


    //***************************************************************
    //
    //  Method:       userNumbers
    //
    //  Description:  Takes user input as a string
    //
    //  Parameters:   N/A
    //
    //  Returns:      N/A
    //
    //**************************************************************

    private String sendNumbers() {
        print("Enter integers to Process: \n");
        String numbersToSend = scanner.nextLine();
        return numbersToSend;
    }

    //Void method that takes no arguments and prints the developerInfo
    public void developerInfo()
    {
        System.out.println("Name:    Nathan Bee");
        System.out.println("Course:  COSC 4301 Modern Programming");
        System.out.println("Project: Four\n");

    }


    // Void function that's easier to type out than the whole system print line
    void print(String output) {
        System.out.println(output);
    }
}

