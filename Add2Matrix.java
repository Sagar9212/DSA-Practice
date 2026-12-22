// Add two matrices

import java.util.Scanner;
public class Add2Matrix {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int rows1 = sc.nextInt();
            int cols1 = sc.nextInt();
            int[][] matrix1 = new int[rows1][cols1];
            for (int i = 0; i < rows1; i++) {
                for (int j = 0; j < cols1; j++) {
                    matrix1[i][j] = sc.nextInt();
                }
            }
            int rows2 = sc.nextInt();
            int cols2 = sc.nextInt();
            if (rows1 != rows2 || cols1 != cols2) {
                System.out.println("Matrices cannot be added due to different dimensions.");
                return;
            }
            int[][] matrix2 = new int[rows2][cols2];
            for (int i = 0; i < rows2; i++) {
                for (int j = 0; j < cols2; j++) {
                    matrix2[i][j] = sc.nextInt();
                }
            }
            int[][] sumMatrix = new int[rows1][cols1];
            for (int i = 0; i < rows1; i++) {
                for (int j = 0; j < cols1; j++) {
                    sumMatrix[i][j] = matrix1[i][j] + matrix2[i][j];
                }
            }
            for (int i = 0; i < rows1; i++) {
                for (int j = 0; j < cols1; j++) {
                    System.out.print(sumMatrix[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}