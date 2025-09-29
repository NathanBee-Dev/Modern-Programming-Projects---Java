import java.security.SecureRandom;

public class Question44Test
{
    private static final int MAX_ARRAY = 15;

    public static void main(String[] args)
    {
        int[] inputArray = new int[MAX_ARRAY];
        Question44Test testObj = new Question44Test();
        Question44Class questionObj = new Question44Class();

        testObj.fillArray(inputArray);
        testObj.displayArray(inputArray);

        System.out.print("\n\nThe average of the elements at index 3 through 8 " +
                "with the second lowest dropped is: ");

        System.out.printf("%.2f%n", questionObj.averageSubArray(inputArray, 3, 8));
    }

    public void fillArray(int[] inputArray)
    {
        SecureRandom randomObj = new SecureRandom();
        for (int i = 0; i < inputArray.length; i++)
        {
            inputArray[i] = randomObj.nextInt(100) + 1;
        }
    }

    public void displayArray(int[] inputArray)
    {
        System.out.println("Elements in the are array are: ");
        for (int idx = 0; idx < inputArray.length; idx++)
        {
            System.out.print(inputArray[idx] + "  ");
        }
    }
}
