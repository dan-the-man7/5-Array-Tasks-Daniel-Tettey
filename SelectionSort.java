import java.util.Arrays;
import java.util.Scanner;

// Sort the array in ascending and descending order
// Linear search
// Binary search

public class SelectionSort {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] testArray = {2,5,8,3,4,6,10,15,20,1,11};

        System.out.println("Please enter the order of sorting [Ascending / Descending]");

        String sortOrder = input.nextLine();

        if (sortOrder.equals("Ascending")) {
            for (int i = 0; i < testArray.length-1; i++) {

            int minimumNumber = testArray[i];
            int minimumIndex = i;

            for (int j = i+1; j < testArray.length; j++) {
                if (minimumNumber > testArray[j]) {
                    minimumNumber = testArray[j];
                    minimumIndex = j;
                }
            }

            if (minimumIndex != i) {
                testArray[minimumIndex] = testArray[i];
                testArray[i] = minimumNumber;
                }
            }

        System.out.println(Arrays.toString(testArray));
        }

        if (sortOrder.equals("Descending")) {

        for (int i = 0; i < testArray.length-1; i++) {

            int maximumNumber = testArray[i];
            int maximumIndex = i;

            for (int j = i+1; j < testArray.length; j++) {
                if (maximumNumber < testArray[j]) {
                    maximumNumber = testArray[j];
                    maximumIndex = j;
                }
            }

            if (maximumIndex != i) {
                testArray[maximumIndex] = testArray[i];
                testArray[i] = maximumNumber;
                }
            }

        System.out.println(Arrays.toString(testArray));
        }
    }
}
