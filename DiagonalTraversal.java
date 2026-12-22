// Perform diagonal traversal of a matrix

import java.util.Scanner;
public class DiagonalTraversal {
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
            diagonalTraversal(matrix);
        }
    }
    public static void diagonalTraversal(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        for (int d = 0; d < rows + cols - 1; d++) {
            int r = d < cols ? 0 : d - cols + 1;
            int c = d < cols ? d : cols - 1;
            while (r < rows && c >= 0) {
                System.out.print(matrix[r][c] + " ");
                r++;
                c--;
            }
        }
    }
}