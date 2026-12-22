import java.util.Arrays;
import java.util.Scanner;

public class arr {
     public static void main(String[] args) {

   
     Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int sum=0,arr1;
        double avg;
        int[] arr = new int[n];
       System.out.println("enter the number");
         for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            sum = sum + arr[i];
        }
            avg=(double)sum/n;

        System.out.println("Array elements are:");

        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
         int min = arr[0];

        for (int i = 1; i < n; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
         int max = arr[0];

        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }   
        
        System.out.println("Addition of all numbers = " + sum);
        System.out.println("Average = " + avg);
         System.out.println("Minimum number = " + min);
          System.out.println("Maximum number = " + max);
           Arrays.sort(arr);

        System.out.println("Sorted Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }



        sc.close();

}
}
