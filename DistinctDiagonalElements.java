// Check if the elements on the diagonal of a matrix are distinct

import java.util.HashSet;
import java.util.Scanner;
public class DistinctDiagonalElements {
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
            HashSet<Integer> diagonalElements = new HashSet<>();
            boolean distinct = true;
            for (int i = 0; i < Math.min(rows, cols); i++) {
                if (!diagonalElements.add(matrix[i][i])) {
                    distinct = false;
                    break;
                }
            }
            System.out.println(distinct);
        }
    }
}