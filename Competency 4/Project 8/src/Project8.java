//********************************************************************
//
//  Developer:            Nathan Bee
//
//  Project #:            Eight
//
//  File Name:            Project8.java
//
//  Course:               COSC 4301 Modern Programming
//
//  Due Date:             11/16/2021
//
//  Instructor:           Fred Kumi
//
//  Description:
//     Convert/Copy a JSON RESTful response to XML, and vice versa.
//
//********************************************************************
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Project8 {
    private String inputFileName;
    private String outputFileName;
    private Scanner userInput;
    private Scanner myReader;
    private FileWriter myWriter;
    private File inputFile;
    private File outputFile;
    private String fileType;
    private boolean dataSection;
    private boolean supportSection;
    protected static final String indention = "    "; //4 spaces is our definition for indention.

    public Project8() {
        userInput = new Scanner(System.in);
    }

    public static void main(String[] args) {
        Project8 obj = new Project8();
        obj.developerInfo();
        obj.userLoop();
    }




    //***************************************************************
    //
    //  Method:       userLoop
    //
    //  Description:  Loop to keep asking user if they want to convert a file or not
    //
    //  Parameters:   N/A
    //
    //  Returns:      boolean
    //
    //**************************************************************
    private void userLoop(){
        int menuItem = 0;
        do {
            System.out.print("\n1. Convert JSON REST API Response To XML\n" +
                    "2. Convert XML REST API Response To JSON\n" +
                    "3. Exit\n" +
                    "Enter Your Selection:");
            if(userInput.hasNextInt()){
                menuItem =  Integer.valueOf(userInput.nextInt());}
            userInput.nextLine();
            try {
                switch (menuItem){
                    case 1:
                        System.out.println("JSON to XML Selected");
                        fileType="json";
                        copyFiles();
                        break;
                    case 2:
                        System.out.println("XML to JSON Selected");
                        fileType="xml";
                        copyFiles();
                        break;
                    case 3:
                        System.out.println("Thank you for using the program.");
                        break;
                    default:
                        System.out.println("Invalid Input");
                }
            }catch (IOException e) {
                System.out.println("File Error: " + e.getMessage());;
                menuItem = 0;
            }
        }while (menuItem !=3);

    }




    //***************************************************************
    //
    //  Method:       getFileType
    //
    //  Description:  Collect input from user for the file type of the input file.
    //
    //  Parameters:   N/A
    //
    //  Returns:      boolean
    //
    //**************************************************************
    private void getFileType() {
        boolean isAcceptable= false;
        //Get type of input file
        while (!isAcceptable) {
            System.out.print("Enter Data Type for your input file: 'XML', or 'JSON':  ");
            fileType = userInput.nextLine();
            isAcceptable = (
                    fileType.equalsIgnoreCase("xml") //if filetype
                            || fileType.equalsIgnoreCase("json"))
                    ? true : false;
        }

    }

    //***************************************************************
    //
    //  Method:       getInputFileName
    //
    //  Description:  Collect input from user for the file name of the input file.
    //
    //  Parameters:   N/A
    //
    //  Returns:      boolean
    //
    //**************************************************************
    private boolean getInputFileName() {
        //Get name of initial file
        System.out.println("Enter name of File to be converted:");
        inputFileName = userInput.nextLine();
        return true;
    }

    //***************************************************************
    //
    //  Method:       getOutputFileName
    //
    //  Description:  Collect input from user for the file name of the output file.
    //
    //  Parameters:   N/A
    //
    //  Returns:      boolean
    //
    //**************************************************************
    private boolean getOutputFileName() {
        //Get name of file to be copied to.
        System.out.println("Enter name of File to be created:");
        outputFileName = userInput.nextLine();
        return true;
    }

    //***************************************************************
    //
    //  Method:       getInputFile
    //
    //  Description:  Create File object with user given name
    //
    //  Parameters:   N/A
    //
    //  Returns:      boolean
    //
    //**************************************************************
    private boolean getInputFile() {
        //Open File with given name
        try {
            inputFile = new File(inputFileName);
        } catch (Exception e) {
            System.out.println("File not found. Please try again.");
            return false;
        }
        return true;
    }

    //***************************************************************
    //
    //  Method:       getOutputFile
    //
    //  Description:  Create File object with user given name
    //
    //  Parameters:   N/A
    //
    //  Returns:      boolean
    //
    //**************************************************************
    private boolean getOutputFile() {
        //Open File with given name

        try {
            if (isFileExist(outputFileName)) { //Can file be created (Did file not exist prior?)
                outputFile = new File(outputFileName);
                return true;
            } else {
                //File exists, print error and return false
                System.out.println("Targeted File for Copy Already Exist");
                return false;
            }
        } catch (IOException e) {
            //File exists, print error and return false
            System.out.println("Targeted File for Copy Already Exist");
            return false;
        }

    }

    //***************************************************************
    //
    //  Method:       isFileExist
    //
    //  Description:  Check if an output file has been created or one already existed
    //
    //  Parameters:   N/A
    //
    //  Returns:      boolean
    //
    //**************************************************************
    private boolean isFileExist(String tempName) throws IOException {
        File tempFile = new File(tempName);
        return tempFile.createNewFile();
    }

    //***************************************************************
    //
    //  Method:       getReader
    //
    //  Description:  Open the Input File using Scanner
    //
    //  Parameters:   N/A
    //
    //  Returns:      boolean
    //
    //**************************************************************
    private boolean getReader() {
        try {
            myReader = new Scanner(inputFile); // Prepare Read Target
        } catch (FileNotFoundException e) {
            System.out.println("File Not Found, Try again");
            return false;
        }
        return true;
    }

    //***************************************************************
    //
    //  Method:       getWriter
    //
    //  Description:  Open Output File for reading
    //
    //  Parameters:   N/A
    //
    //  Returns:      boolean
    //
    //**************************************************************
    private boolean getWriter() {
        try {
            myWriter = new FileWriter(outputFile); //Prepare Copy Target

        } catch (Exception e) {
            System.out.println("Cannot Access File, Please Try again.");
            return false;
        }
        return true;
    }



    //***************************************************************
    //
    //  Method:       isValidInput
    //
    //  Description:  Checks if there are problems with the user input
    //
    //  Parameters:   string Input
    //
    //  Returns:      boolean
    //
    //**************************************************************
    private boolean isValidInput(String userInput){
        boolean isValid = true;
        String pattern = "[\\s/*\\\\?<>\"]";
        if(userInput.isEmpty() || userInput.isBlank() || userInput.contains(pattern)){isValid = false;}
        if (!isValid){ System.out.println("Check your filename and try again.");}
        return isValid;
    }


    //***************************************************************
    //
    //  Method:       copyFiles
    //
    //  Description:  Primary Processing Method, runs the Reader Loops, Writer Loops, and Copy Loops
    //
    //  Parameters:   N/A
    //
    //  Returns:      boolean
    //
    //**************************************************************
    public void copyFiles() throws IOException {
        boolean Check = false;
        //Begin Reader Loop
        inputLoop();

        //Begin Writer Loop
        outputLoop();

        //Begin Copy Loop
        copyLoop();

        //Begin Shutdown
        myWriter.close();
        myReader.close();
        System.out.println("Copy Successful");
    }

    //***************************************************************
    //
    //  Method:       inputLoop
    //
    //  Description:  Starts up the loop to set all input data
    //
    //  Parameters:   N/A
    //
    //  Returns:      N/A
    //
    //**************************************************************
    private void inputLoop() {
        boolean Check = false;
        do {
            if (getInputFileName())
            {
                if (isValidInput(inputFileName))
                {
                    if (getInputFile())
                    {
                        if (getReader())
                        {
                            Check = true;
                        }
                    }
                }
            }
        } while (!Check);
    }


    //***************************************************************
    //
    //  Method:       outputLoop()
    //
    //  Description:  Starts up the loop to set all output data and classes in place
    //
    //  Parameters:   N/A
    //
    //  Returns:      N/A
    //
    //**************************************************************
    private void outputLoop()   {
        boolean Check = false;
        do
        {
            if (getOutputFileName())
            {
                if (isValidInput(outputFileName))
                {
                    if (getOutputFile())
                    {
                        if (getWriter())
                        {
                            Check = true;
                        }
                    }
                }
            }
        } while (!Check);

    }

    //***************************************************************
    //
    //  Method:       copyLoop()
    //
    //  Description:  Starts up the loop that iterates every line of the file.
    //                  It calls the translate function before writing.
    //
    //  Parameters:   N/A
    //
    //  Returns:      N/A
    //
    //**************************************************************
    private void copyLoop() throws IOException {
        for (int lineCount = 0; myReader.hasNextLine(); ++lineCount) {
            String data = myReader.nextLine();
            data = translateData(data, lineCount);
            if (!data.equals("")) {
                myWriter.write(data);
                //System.out.print(data);
            }
        }


    }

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
        System.out.println("Course:  4301 Modern Programming");
        System.out.println("Project: Eight");

    } // End of the developerInfo method

    //***************************************************************
    //
    //  Method:       translateData
    //
    //  Description:  depending on initial filetype, calls a specific parsing function
    //
    //  Parameters:   N/A
    //
    //  Returns:      N/A
    //
    //**************************************************************
    private String translateData(String data, int lineCount) {
        String translatedLine = "";
        if (fileType.equalsIgnoreCase("xml")) {
            translatedLine = parseXML(data, lineCount);
        }
        else if (fileType.equalsIgnoreCase("json"))
        {
            translatedLine = parseJSON(data,lineCount);
        }
        return translatedLine;
    }

    //***************************************************************
    //
    //  Method:       parseJson
    //
    //  Description:  takes a line of data, and the current lineCount, and returns the converted data
    //
    //  Parameters:  String: data, int: lineCount
    //
    //  Returns:      String
    //
    //**************************************************************
    private String parseJSON(String data, int lineCount) {
        String parsedLine = "";
        if (data.contains("{") && lineCount == 0){
            parsedLine =  "<?xml version=\"1.0\" encoding=\"UTF-8\" ?>\n" +
                    "<root>";
        }
        else if (data.contains("per_page")){
            parsedLine = indent(1) +"<per_page>" + stripToDigits(data) + "</per_page>";
        }
        else if (data.contains("total_pages")){
            parsedLine = indent(1) +"<total_pages>" + stripToDigits(data) + "</total_pages>";
        }
        else if (data.contains("page")){
            parsedLine = indent(1) +"<page>" + stripToDigits(data) + "</page>";
        }
        else if (data.contains("total")){
            parsedLine = indent(1) + "<total>" + stripToDigits(data) + "</total>";
        }
        else if (!dataSection && data.contains("data"))
            dataSection = true;
        else if (dataSection) {
            if (data.contains("{"))
                parsedLine = indent(1) + "<data>";
            else if (data.contains("id"))
                parsedLine = indent(2) + "<id>" + stripToDigits(data) + "</id>";
            else if (data.contains("email"))
                parsedLine = indent(2) + "<email>" + stripToString(data) + "</email>";
            else if (data.contains("first_name"))
                parsedLine = indent(2) + "<first_name>" + stripToString(data) + "</first_name>";
            else if (data.contains("last_name"))
                parsedLine = indent(2) + "<last_name>" + stripToString(data) + "</last_name>";
            else if (data.contains("avatar"))
                parsedLine = indent(2) + "<avatar>" + stripToString(data,1) + "</avatar>";
            else if (data.contains("}") )
                parsedLine = indent(1) + "</data>";
            else if (data.contains("]")){
                dataSection = false;
            }
        }
        else if (!supportSection && data.contains("support") ){
            parsedLine = indent(1) + "<support>";
            supportSection = true;
        }
        else if (supportSection){
            if (data.contains("url"))
                parsedLine = indent(2) + "<url>" + stripToString(data) + "</url>";
            else if (data.contains("text"))
                parsedLine = indent(2) + "<text>" + stripToString(data,1) + "</text>";
            else if (data.contains("}")) {
                parsedLine = indent(1) + "</support>";
                supportSection = false;
            }
        }
        else
            parsedLine = "</root>";

        if (!parsedLine.equals("</root>") && !parsedLine.equals("")) parsedLine+="\n";

        return parsedLine;
    }

    //***************************************************************
    //
    //  Method:       parseXML
    //
    //  Description:  takes a line of data, and the current lineCount, and returns the converted data
    //
    //  Parameters:  String: data, int: lineCount
    //
    //  Returns:      String
    //
    //**************************************************************
    private String parseXML(String data, int lineCount) {
        String parsedLine = "";
        data = data.strip();
        //int xmlIndex = data.indexOf(">");
        int xmlEndex = data.indexOf("</");
        if (data.contains("?xml") ){
            parsedLine =  "";}
        else if (data.contains("root") && lineCount == 1) {
            parsedLine = "{";}
        else if (data.contains("per_page")){
            parsedLine = indent(1) + "\"per_page\": " + stripToDigits(data) + ",";}
        else if (data.contains("total_pages")){
            parsedLine = indent(1) + "\"total_pages\": "+ stripToDigits(data) + ",";}
        else if (data.contains("page")){
            parsedLine = indent(1) + "\"page\": " + stripToDigits(data) + ",";}
        else if (data.contains("total")){
            parsedLine = indent(1) + "\"total\": " + stripToDigits(data) + ",";
        }
        else if (!dataSection && data.contains("data")) {
            parsedLine = indent(1) + "\"data\": [" +
                    "\n" + indent(2) + "{";
            dataSection = true;
        }
        else if (dataSection) {
            if (data.contains("<data>")){
                parsedLine = indent(2) + "{";}
            else if (data.contains("id")){
                parsedLine = indent(3) + "\"id\": " + stripToDigits(data) + ",";}
            else if (data.contains("email")){
                parsedLine = indent(3) + "\"email\": \"" + stripToString(data,">",xmlEndex) + "\",";}
            else if (data.contains("first_name")){
                parsedLine = indent(3) + "\"first_name\": \"" + stripToString(data,">",xmlEndex) + "\",";}
            else if (data.contains("last_name")){
                parsedLine = indent(3) + "\"last_name\": \"" + stripToString(data, ">",xmlEndex) + "\",";}
            else if (data.contains("avatar")){
                parsedLine = indent(3) + "\"avatar\": \"" + stripToString(data,">",xmlEndex) + "\"";}
            else if (data.contains("</data>") &&  myReader.hasNext("<data>")){
                parsedLine = indent(2) + "},";}
            else if (data.contains("</data>")) {
                parsedLine = indent(2) + "}" +
                        "\n" + indent(1) + "],";
                dataSection = false;
            }
        }
        else if (!supportSection && data.contains("support") ){
            parsedLine = indent(1) + "\"support\": {";
            supportSection = true;
        }
        else if (supportSection){
            if (data.contains("url"))
                parsedLine = indent(2) + "\"url\": \"" + stripToString(data,">", xmlEndex)+ "\",";
            else if (data.contains("text"))
                parsedLine = indent(2) + "\"text\": \"" + stripToString(data,">", xmlEndex) + "\"";
            else if (data.contains("support")) {
                parsedLine = indent(1) + "}";
                supportSection = false;
            }
        }
        else
            parsedLine = "}";

        if (!parsedLine.equals("</root>") && !parsedLine.equals("")) parsedLine+="\n";

        return parsedLine;
    }


    //***************************************************************
    //
    //  Method:       indent
    //
    //  Description:  returns the requested amount of indentation as a string
    //
    //  Parameters:  int: indentCount
    //
    //  Returns:      String
    //
    //**************************************************************
    public String indent(int indentCount){
        String returnString = "";
        for(int count = 0; count < indentCount; ++count){
            returnString += indention;
        }
        return returnString;
    }

    //***************************************************************
    //
    //  Method:       stripToString
    //
    //  Description:  Overloaded functions that carefully substring out the desired data.
    //
    //  Parameters:  String: data, String: startCut, int: cutoff
    //
    //  Returns:      String
    //
    //**************************************************************
    public String stripToString(String data){
        return stripToString(data, 2);
    }
    public String stripToString(String data, int cutOff) {
        return stripToString(data, ":", data.length() - cutOff);
    }
    public String stripToString(String data, String startCut, int cutoff){
        int subStringStart = data.indexOf(startCut);
        subStringStart += startCut.equalsIgnoreCase(":") ? 3 : 1;
        return data.substring(subStringStart, cutoff);
    }
    //***************************************************************
    //
    //  Method:       stripToDigits
    //
    //  Description:  simple function that removes anything that isn't numbers from a string
    //
    //  Parameters:  String: data
    //
    //  Returns:      String
    //
    //**************************************************************
    public int stripToDigits(String data){
        return Integer.parseInt(data.replaceAll("\\D+",""));
    }
}


