// Find the sum of each row of a matrix and store it in an array

import java.util.Scanner;
public class RowSumMatrix {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] matrix = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        int[] rowSums = new int[rows];
        for (int i = 0; i < rows; i++) {
            int sum = 0;
            for (int j = 0; j < cols; j++) {
                sum += matrix[i][j];
            }
            rowSums[i] = sum;
        }
        for (int i = 0; i < rows; i++) {
            System.out.print(rowSums[i] + " ");
        }
        }
    }
}