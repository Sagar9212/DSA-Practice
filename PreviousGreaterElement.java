// // Write a program to take an array arr[] of integers as input, the task is to find the previous greater element for each element of the array in order of their appearance in the array. Previous greater element of an element in the array is the nearest element on the left which is greater than the current element. If there does not exist next greater of current element, then previous greater element for current element is -1.

// N.B:
// - Print the output for each element in a comma separated fashion.
// - Do not use Stack, use brute force approach (nested loop) to solve.

import java.util.Scanner;
public class PreviousGreaterElement {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            findPreviousGreater(arr);
        }
    }
    public static void findPreviousGreater(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int previousGreater = -1;
            for (int j = i - 1; j >= 0; j--) {
                if (arr[j] > arr[i]) {
                    previousGreater = arr[j];
                    break;
                }
            }
            System.out.print(previousGreater);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
    }
}