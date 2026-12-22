// Check if a matrix is symmetric

import java.util.Scanner;
public class SymmetricMatrix {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int rows = sc.nextInt();
            int cols = sc.nextInt();
            if (rows != cols) {
                System.out.println("False");
                return;
            }
            int[][] matrix = new int[rows][cols];
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    matrix[i][j] = sc.nextInt();
                }
            }
            boolean isSymmetric = checkSymmetric(matrix);
            System.out.println(isSymmetric);
        }
    }
    public static boolean checkSymmetric(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] != matrix[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }
}