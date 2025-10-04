import java.util.Arrays;
import java.util.Scanner;

public class Swap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Please enter the indexes of 2 values to swap in this array: {2,5,8,3,4,6,10,15,20,1,11} ");

        int num1 = input.nextInt();

        int num2 = input.nextInt();

        int[] testArray = {2,5,8,3,4,6,10,15,20,1,11};

        for (int i = 0; i < testArray.length; i++) {
            int tempNum = testArray[num1];
            testArray[num1] = testArray[num2];
            testArray[num2] = tempNum;
        }

        System.out.println("This is the new array");

        System.out.println(Arrays.toString(testArray));

        // for (int e: testArray) {
        //     System.out.print(e + " ");
        // }

    }
}