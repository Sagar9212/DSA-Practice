// Write a program to take an integer array arr and an integer k as inputs. The task is to find the first negative integer in each subarray of size k moving from left to right. If no negative exists in a window, print "0" for that window. Print the results separated by spaces as output.

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;
public class FirstNegativeInWindow {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            int k = sc.nextInt();
            findFirstNegative(arr, k);
        }
    }
    public static void findFirstNegative(int[] arr, int k) {
        Deque<Integer> deque = new ArrayDeque<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                deque.offerLast(i);
            }
            if (i >= k - 1) {
                while (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
                    deque.pollFirst();
                }
                if (deque.isEmpty()) {
                    System.out.print("0 ");
                } else {
                    System.out.print(arr[deque.peekFirst()] + " ");
                }
            }
        }
    }
}