import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Please enter the value you would like to search for:");

        int value = input.nextInt();

        int[] testArray = {2,5,8,3,4,6,10,15,20,1,11};

        int low = 0;

        int high = testArray.length-1;

        int sortIndex = -1;

        while (high >= low) {

            int mid = (low + high) / 2;

            if (value < testArray[mid]) {
                high = mid - 1;
            }

            else if (value == testArray[mid]) {
                sortIndex = mid;
                break;
            }

            else {
                low = mid + 1;
            }
        }
        
        if (sortIndex != -1) {
            System.out.println("Value is at index " + sortIndex);
        }
        else {
            System.out.println("The value being searc cannot be found");
        }



    }
}