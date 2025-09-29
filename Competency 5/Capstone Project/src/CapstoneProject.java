import java.sql.*;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class CapstoneProject {
    Connection databaseConnection;
    Scanner userInput;

    public CapstoneProject() {
        databaseConnection = null;
        userInput = new Scanner(System.in);
    }

    public static void main(String[] args) {
        CapstoneProject instance = new CapstoneProject();
        instance.developerInfo();
        instance.userInteractionLoop();
        //instance.initialize();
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
        System.out.println("Project: Capstone Project\n");

    } // End of the developerInfo method




    // ***************************************************************
    //
    // Method:      | initialize()
    //
    // Description: | Method calls the database connection method to set the new connection
    //              | Alerts users and prevents further actions if connection failed.
    //
    // Parameters:  None
    //
    // Returns:     N/A
    //
    // **************************************************************
    private void initialize() {
        databaseConnection = connectToDatabase();
        if (databaseConnection == null){
            System.out.println("Double-Check Database and try again later. Goodbye.");
        } else{
            userInteractionLoop();
        }
    }

    // ***************************************************************
    //
    // Method:      connectToDatabase()
    //
    // Description: Connects to the local/ACC database
    //              Catches exceptions and reports issue.
    //
    // Parameters:  None
    //
    // Returns:     connection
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


    // ***************************************************************
    //
    // Method:      | userInteractionLoop()
    //
    // Description: | The main menu
    //              |
    //
    // Parameters:  None
    //
    // Returns:     N/A
    //
    // **************************************************************
    private void userInteractionLoop() {
        boolean exit = false;
        menuPrint();
        while(!exit){
            if(userInput.hasNextInt()){
                int switchNum = userInput.nextInt();
                switch (switchNum) {
                    case 1 -> selectAuthors();
                    case 2 -> addNewAuthor();
                    case 3 -> editAuthor();
                    case 4 -> addNewBookTitle();
                    case 5 -> selectAuthorCatalogue();
                    case 6 -> deleteAuthor();
                    case 7 -> exit = shutdown();
                    default -> System.out.println("Invalid number");
                }
            }
            if(!exit){ menuPrint();}
        }
    }

    // ***************************************************************
    //
    // Method:      |
    //
    // Description: |
    //              |
    //
    // Parameters:  None
    //
    // Returns:     N/A
    //
    // **************************************************************
    private void selectAuthors() {
        try (

                Statement statement = databaseConnection.createStatement();
                ResultSet resultSet = statement.executeQuery(
                        "SELECT authorID, firstName, lastName FROM Authors") ) {

            // get ResultSet's meta data
            ResultSetMetaData metaData = resultSet.getMetaData();
            int numberOfColumns = metaData.getColumnCount();

            System.out.printf("Authors Table of Books Database:%n%n");

            // display the names of the columns in the ResultSet
            for (int i = 1; i <= numberOfColumns; i++) {
                System.out.printf("%-8s\t", metaData.getColumnName(i) );
            }
            System.out.println();

            // display query results
            while (resultSet.next()) {
                for (int i = 1; i <= numberOfColumns; i++) {
                    System.out.printf("%-8s\t", resultSet.getObject(i) );
                }
                System.out.println();
            }
        }
        catch (SQLException | NullPointerException e) {
            System.out.println("There was an error when trying to select from the database. Check database or connection.");
        }
    }


    // ***************************************************************
    //
    // Method:      | addNewAuthor()
    //
    // Description: | Takes
    //              |
    //
    // Parameters:  None
    //
    // Returns:     N/A
    //
    // **************************************************************
    private void addNewAuthor() {
        boolean isValid = false;
        String firstName;
        String lastName;
        String sqlStatement = "";
        while (!isValid){
            System.out.println("To add an author, both first and last names are required:");
            System.out.print("Enter both names in the form 'first'  'last': " );
            firstName = userInput.next();
            lastName = userInput.next();
            System.out.println("You entered: " + firstName + " " + lastName +". Is this correct? <Y/N>");
            if(!userInput.next().equalsIgnoreCase("Y")){
                firstName=lastName="";
                isValid = false;
            } else {
                sqlStatement = "INSERT INTO Authors (FirstName,LastName) VALUES ('%s','%s')".formatted(firstName,lastName);
                isValid=true;
            }
        }
        try {
            Statement statement = databaseConnection.createStatement();
            statement.executeUpdate(sqlStatement);
        }
        catch (SQLException | NullPointerException e) {
            System.out.println("There was an error when inserting into the database. Check database or connection.");
        }
    }

    // ***************************************************************
    //
    // Method:      | editAuthor
    //
    // Description: | asks user which author they're looking for, and then asks for
    //              | them to supply the correct data to replace.
    //
    // Parameters:  None
    //
    // Returns:     N/A
    //
    // **************************************************************
    private void editAuthor() {
        boolean isValid;
        String firstName;
        String newFirst;
        String lastName;
        String newLast;
        String sqlStatement = "";
        //Get current information, so we're sure we get the right one.
        do {
            System.out.println("To edit an author, please supply both first and last names:");
            System.out.print("Enter both names in the form 'first'  'last': " );
            firstName = userInput.next();
            lastName = userInput.next();
            System.out.println("You entered: " + firstName + " " + lastName +". Is this correct? <Y/N>");
            if(!userInput.next().equalsIgnoreCase("Y")){
                firstName=lastName="";
                isValid = false;
            } else {

                isValid=true;
            }
        }while (!isValid);


        // Get new information to replace old.
        do{
            System.out.println("Now, please enter the corrected/edited information.");
            System.out.print("Enter both names in the form 'first'  'last': " );
            newFirst = userInput.next();
            newLast = userInput.next();
            System.out.println("You entered: " + newFirst + " " + newLast +". Is this correct? <Y/N>");
            if(!userInput.next().equalsIgnoreCase("Y")){
                firstName=lastName="";
                isValid = false;
            } else {
                sqlStatement = "UPDATE Authors SET FirstName = '%s', LastName = '%s' WHERE FirstName = '%s' AND LastName = '%s';".formatted(
                        newFirst,newLast,firstName,lastName);
                isValid=true;
            }
        }while (!isValid);

        try {
            Statement statement = databaseConnection.createStatement();
            statement.executeQuery(sqlStatement);
        }
        catch (SQLException | NullPointerException e) {
            System.out.println("There was an error when editing the database. Check database or connection.");
        }
    }

    // ***************************************************************
    //
    // Method:      | addNewBookTitle()
    //
    // Description: |
    //              |
    //
    // Parameters:  None
    //
    // Returns:     N/A
    //
    // **************************************************************
    private void addNewBookTitle() {
        //Remember that the book must have an entry in the AuthorISBN table
        boolean isValid = false;
        String firstName = "";
        String lastName = "";
        String bookTitle;
        int isbn = 0;
        int edition = 0;
        int year = 0;
        String sqlStatement = "";
        while (!isValid){
            try {
                System.out.println("To add a book, you must supply: Author Name, book title, isbn, and year");
                System.out.print("Enter both names in the form 'first'  'last': ");
                firstName = userInput.next();
                lastName = userInput.next();
                System.out.print("Enter book title:");
                bookTitle = userInput.next();
                System.out.print("Enter ISBN:");
                isbn = userInput.nextInt();
                System.out.print("Enter Edition:");
                edition = userInput.nextInt();
                System.out.print("Finally, Enter the copyright year:");
                year = userInput.nextInt();

                System.out.println("You entered: " + firstName + " " + lastName + ", Title:" + bookTitle+ ", ISBN:" +isbn+ ", Year:" +year+ " Is this correct? <Y/N>");
                if (!userInput.next().equalsIgnoreCase("Y")) {
                    firstName = lastName = "";
                    isValid = false;
                } else {
                    sqlStatement = "INSERT INTO Titles (ISBN, Title, EditionNumber, Copyright)\n" +
                            "  VALUES ('%s','%s','%s','2012');".formatted(isbn,bookTitle,edition,year);
                    isValid = true;
                }
            } catch (NoSuchElementException e){
                System.out.println("Invalid Input.");
                isValid = false;
            }
        }
        try {
            Statement statement = databaseConnection.createStatement();
            statement.executeUpdate(sqlStatement);
            statement.close();
            statement = databaseConnection.createStatement();
            sqlStatement = ("INSERT INTO AuthorISBN (AuthorID, ISBN) VALUES (" +
                    "(SELECT AuthorID FROM Authors WHERE FirstName ='%s' AND LastName = '%s'), %d);").formatted(firstName,lastName,isbn);
            statement.executeUpdate(sqlStatement);
        }
        catch (SQLException | NullPointerException e) {
            System.out.println("There was an error when inserting into the database. Check database or connection.");
        }
    }

    // ***************************************************************
    //
    // Method:      |select AuthorCatalogue
    //
    // Description: |Select a specific author and list all books for that author. Include each book’s title,
    //              |year and ISBN. Order the information alphabetically by the author’s last then first name.
    //
    // Parameters:  None
    //
    // Returns:     N/A
    //
    // **************************************************************
    private void selectAuthorCatalogue() {


    }
    // ***************************************************************
    //
    // Method:      | deleteAuthor
    //
    // Description: |
    //              |
    //
    // Parameters:  None
    //
    // Returns:     N/A
    //
    // **************************************************************
    private void deleteAuthor() {
        boolean isValid = false;
        String firstName;
        String lastName;
        String sqlStatement = "";
        while (!isValid){
            System.out.println("To remove an author, both first and last names are required:");
            System.out.print("Enter both names in the form 'first'  'last': " );
            firstName = userInput.next();
            lastName = userInput.next();
            System.out.println("You entered: " + firstName + " " + lastName +". Is this correct? <Y/N>");
            if(!userInput.next().equalsIgnoreCase("Y")){
                firstName=lastName="";
                isValid = false;
            } else {
                sqlStatement = "SELECT AuthorID FROM Authors WHERE FirstName='%s' AND LastName='%s' ".formatted(firstName,lastName);
                isValid=true;
            }
        }
        try {
            Statement statement = databaseConnection.createStatement();
            ResultSet resultSet = statement.executeQuery(sqlStatement);
            int authorID = resultSet.getInt("AuthorID");
            statement.close();
            statement = databaseConnection.createStatement();
            statement.executeUpdate("DELETE FROM Authors WHERE AuthorID = %d".formatted(authorID));
            statement.close();
            statement = databaseConnection.createStatement();
            statement.executeUpdate("DELETE Titles, AuthorISBN FROM Titles INNER JOIN AuthorISBN ON AuthorISBM.ISBN = Titles.ISBN WHERE AuthorISBN.AuthorID = %d ".formatted(authorID));
        }
        catch (SQLException | NullPointerException e) {
            System.out.println("There was an error when editing the database. Check database or connection.");
        }
    }
    // ***************************************************************
    //
    // Method:      | shutdown()
    //
    // Description: | Close the database connection and
    //              | print shutdown message
    //
    // Parameters:  None
    //
    // Returns:     N/A
    //
    // **************************************************************
    private boolean shutdown() {
        try {
            databaseConnection.close();
        } catch (SQLException e) {
            System.out.println("Could not close connection. Try again?");
            return false;
        }
        return true;
    }
    // ***************************************************************
    //
    // Method:      | menuPrint()
    //
    // Description: | Just prints the big menu as it takes up a lot of
    //              | space as it is. Uses Java 15+ Text Block feature.
    //
    // Parameters:  None
    //
    // Returns:     N/A
    //
    // **************************************************************
    private void menuPrint() {
        System.out.println("""
                
                1. Select all authors from the Authors table.
                2. Add a new author to the Authors table.
                3. Edit the existing information of an author.
                4. Add a new book title for an author. (Remember that the book must have an entry in the
                AuthorISBN table.).
                5. [Unfinished] Select a specific author and list all books for that author. Include each book’s title, year and
                ISBN. Order the information alphabetically by the author’s last then first name.
                6. Delete an author.
                7. Exit""");
        System.out.print("Enter # for Selection:");
    }

}
