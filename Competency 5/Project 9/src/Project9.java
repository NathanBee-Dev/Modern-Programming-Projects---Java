//******************************************************************************
//
//  Developer:     Nathan Bee
//
//  Project #:     Project 9
//
//  File Name:     Project9.java
//
//  Course:        COSC 4301 - ModernProgramming
//
//  Due Date:      12/03/2021
//
//  Instructor:    Fred Kumi
//
//  Description:   A program that allows a student to generate and answer random questions at
//                  levels of their choosing.
//
//******************************************************************************


import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.security.SecureRandom;
import java.util.*;

public class Project9 {
    final static char[] operatorsList = {'*', '%','-','+'};
    public Random rand = new SecureRandom();
    Scanner scanner = new Scanner(System.in);
    PrintStream fileOut; //Necessary to initiate the secondary output of the program

    //The main method
    public static void main(String[] args) {
        // Create instance
        Project9 instance = new Project9();
        if(instance.confirmation()) { //Make sure nothing else runs if the file isn't made.
            instance.developerInfo();
            instance.orderOfOperations();
            instance.levelMenu();
        }
    }


    //boolean function checks if user wants to create/overwrite a file
    boolean confirmation(){
        String input;
        System.out.print("This program will create and/overwrite a file called Project9-Output.txt." +
                "\n Do you confirm? Enter Y for yes, anything else to exit now:");
        input = scanner.nextLine();
        return (input.equalsIgnoreCase("Y") ? fileOutMaker() : false);
    }

    //This boolean method makes sure the program sets up the output file
    boolean fileOutMaker(){
        boolean FileMade;
        try {
            fileOut = new PrintStream("./Project9-Output.txt");
            FileMade = true;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            FileMade = false;
            System.out.println("Output File Failed. Program Halted.");
        }
        return FileMade;
    }

    //Void method that takes no arguments and prints the developerInfo
    public void developerInfo()
    {
        doubleOutput("Name:    Nathan Bee");
        doubleOutput("Course:  COSC 4301 Modern Programming");
        doubleOutput("Project: Eight\n");

    }

    //void function that prints the order of operations used in this program
    void orderOfOperations(){
        doubleOutput("For the sake of calculations, the order of operators to evaluate here is:" +
                "\n1. *     2. %    3. -    4. +");
    }


    //void Function to create Menu for three levels
    void levelMenu() {
        int levelSelect = 0;
        boolean inputValid = false;
        //Ask user which level
        doubleOutput(
                "\n1. Basic" +
                        "\n2. Intermediate" +
                        "\n3. Advanced" +
                        "\nAny other integer will Exit" +
                        "\nEnter a number to choose a level:" );
        while (!inputValid) {
            try {
                fileOut.println("" + (levelSelect = scanner.nextInt()));
                inputValid = true;

                switch (levelSelect){
                    //First level calls Basic Function Loop
                    case 1:
                        //Second level calls Intermediate Function Loop
                    case 2:
                        //Third Level calls Advanced Function Loop
                    case 3:
                        studentLoop(levelSelect);
                        break;
                    default:
                        exit();
                }
            } catch (InputMismatchException e) {
                doubleOutput("Input invalid. Only use integers please.");
                inputValid = false;
            } finally {
                scanner.nextLine();
            }
        }


    }
    /*
     */
    //Question generator, takes level, prints question and returns answer.{
    int questionGenerator(int level){
        int questionAnswer; //Answer of generated question
        String question = ""; //Text version of question
        ArrayList<Integer> operators = new ArrayList<>(); //List of operands in order
        ArrayList<Integer> operands = new ArrayList<>(); //List of operators in order

        operands.add(rand.nextInt(9)+1); // Initial operand
        for(int currentLevel = 0; currentLevel < level; ++currentLevel){
            operators.add(rand.nextInt(4)); // Add 1 operator per level
            operands.add(rand.nextInt(9)+1); // Add 1 operand per level
        }
        question += " " + operands.get(0); //Add initial operand
        for(int index = 0; index < level; ++index){ //Add each operator and next operand
            question += " " + operatorsList[operators.get(index)] + " " + operands.get(index+1);
        }
        doubleOutput("Your question is:" + question + " = ?" +
                "\nWhat is '?'"); //Prompt student for question.

        questionAnswer = problemSolver(operands,operators);


        return questionAnswer;
    }


    //This void function takes the intended problem level, and loops through
    // questions designed by the called questionGenerator() function.
    // It checks student input to make sure they are correct or not for up to 5 problems.
    void studentLoop (int level) {
        //stop= false;
        boolean stop = false;
        //while(!stop){
        while (!stop) {
            //for 5 loops{
            int userAnswer;
            String exit;
            for (int loopCount = 0; loopCount < 5; ++loopCount) {
//                        Answer = questionGenerator(level 1)
                int answer = questionGenerator(level);
//                          get answer from user
                fileOut.println("" + (userAnswer = scanner.nextInt()));
                scanner.nextLine();
//                        while(user is wrong){
                while (userAnswer != answer) {
//                            tell them they are wrong
                    incorrectAnswer();
                    doubleOutput("What is '?'");
                    fileOut.println("" + (userAnswer = scanner.nextInt()));
                    scanner.nextLine();
                }
//                tell user they are right
                correctAnswer();

            }
//                    ask if they want to go again
            if (willContinue(level))
                stop = false;
            else stop = true;
//                    call level menu
        }
        if (level == 3){
            exit();
        } else
            levelMenu();
    }



    //Default call for the problem solver function, which takes the operators and operands
    // from the questionGenerator() function as Arrays, then starts the recursive overloaded
    // function with the initial multiplication operator selected.
    public int problemSolver(ArrayList<Integer> operands, ArrayList<Integer> operators)
    {
        return  problemSolver(operands,operators,0);
    };

    //int-returning Recursive function that solves a problem by evaluating expressions and replacing operators
    // with the results of those expressions, until there is only one result.
    private int problemSolver(ArrayList<Integer> operands, ArrayList<Integer> operators, int currentOperator){
        int problemAnswer; // Answer to the given problem
        int opIndex; //index of the wanted operator
        int firstOperand; // index of the first number
        int secondOperand; // index of the second number
        if (currentOperator <= 3 && operands.size() != 1) {
            opIndex = operators.indexOf(currentOperator);
            if (opIndex == -1){
                problemAnswer = problemSolver(operands,operators,currentOperator+1);
            }
            else
            {
                firstOperand = operands.get(opIndex); // define first value for evaluation
                secondOperand = operands.get(opIndex+1); //define second value for evaluation
                switch (currentOperator) // call a specific function based on a specific
                {
                    case 0: // Multiplication *
                        operands.set(opIndex, getProduct(firstOperand, secondOperand));
                        break;
                    case 1: //Modulo %
                        operands.set(opIndex, getMod(firstOperand, secondOperand));
                        break;
                    case 2: //Subtraction -
                        operands.set(opIndex, getDifference(firstOperand, secondOperand));
                        break;
                    case 3: //Addition +
                        operands.set(opIndex, getSum(firstOperand, secondOperand));
                        break;
                }
                operators.remove(opIndex); //Remove the operator
                operands.remove(opIndex+1);
                problemAnswer = problemSolver(operands,operators, currentOperator);
            }
        }
        else {
            problemAnswer = operands.get(0); // return final result
        }
        return problemAnswer;
    }


    //Simple Function that takes 2 numbers, and returns their product
    int getProduct(int num1,int num2){
        return num1 * num2;
    }
    //Simple Function that takes 2 numbers, and returns their remainder
    int getMod(int num1,int num2){
        return num1 % num2;
    }
    //Simple Function that takes 2 numbers, and returns their difference
    int getDifference(int num1, int num2){
        return num1 - num2;
    }
    //Simple Function that takes 2 numbers, and returns their sum
    int getSum(int num1, int num2){
        return num1 + num2;
    }


    // void function that prints a message to both console and a file.
    void doubleOutput(final String message){
        System.out.println(message);
        fileOut.println(message);
    }

    // boolean function that returns true when continuing, or false when not.
    boolean willContinue(int level) {
        int input;
        if(level !=3){
            doubleOutput("Do you wish to:" +
                    "\n1.go again" +
                    "\nor" +
                    "\n2.Try something else?");}
        else
        {
            doubleOutput("Do you wish to continue? 1. YES 2. NO");
        }
        fileOut.println("" + (input = scanner.nextInt()));
        scanner.nextLine();
        return (input == 2 ? false : true);
    }


    //void function that prints a random response to a correct answer.
    void correctAnswer(){
        ArrayList<String> correctArray = new ArrayList<>(Arrays.asList(
                "Excellent!",
                "Very good!",
                "Nice work!",
                "Way to go!",
                "Keep up the good work!"
        ));
        doubleOutput(correctArray.get(rand.nextInt(5))+"\n");
    }

    //void function that prints a random response to an incorrect answer.
    void incorrectAnswer(){
        ArrayList<String> incorrectArray = new ArrayList<>(Arrays.asList(
                "That is incorrect!",
                "No. Please try again!",
                "Wrong, Try once more!",
                "No. Don’t give up!",
                "Incorrect. Keep trying"
        ));
        doubleOutput(incorrectArray.get(rand.nextInt(5)));
    }

    //void function that prints whenever the program has ended properly.
    void exit(){
        doubleOutput("Thank you for playing. Your output has been logged in \"Project9-Output.txt\"");
    }
}
