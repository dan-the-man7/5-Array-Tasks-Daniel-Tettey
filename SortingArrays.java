import java.util.Scanner;

public class SortingArrays {
    public static void main (String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Please enter a value to find index in array: ");

        int num = input.nextInt();

        int[] testArray = {2,5,8,3,4,6,10,15,20,1,11};

        int index = -1;

        for (int i = 0; i < testArray.length; i++) {
            if ((int)num == testArray[i]) {
                index = i;
                System.out.println("This value is found at index " + index);
                break;
            }
            else {
                index = -1;
                System.out.println("This value cannot be found. ");
                break;
            }
        }

        // System.out.println(index);

        // if (index > -1 ) {
        //     System.out.println("This value is found at index " + index);
        // }
        // else {
        //     System.out.println("This value cannot be found. ");
        // }
    }
}