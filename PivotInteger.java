//Write a Program to take a positive integer n as input, and find the pivot integer x such that the sum of all elements between 1 and x inclusively equals the sum of all elements between x and n inclusively. Print the pivot integer x. If no such integer exists, print -1. Assume that it is guaranteed that there will be at most one pivot integer for the given input

import java.util.Scanner;
public class PivotInteger {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int result = findPivotInteger(n);
            System.out.println(result);
        }
    }
    public static int findPivotInteger(int n) {
        int totalSum = n * (n + 1) / 2;
        int x = (int) Math.sqrt(totalSum);
        if (x * x == totalSum) {
            return x;
        }
        return -1;
    }
}