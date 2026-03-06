import java.util.Scanner;
public class Transpose {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the order N of the square matrix: ");
        int n = sc.nextInt();
        int[][] matrix = new int[n][n];
        int[][] transpose = new int[n][n];
        System.out.println("Enter the elements of the matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                transpose[i][j] = matrix[j][i];
            }
        }
        System.out.println("\nOriginal Matrix:");
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i1][j] + " ");
            }
            System.out.println();
        }
        System.out.println("\nTranspose Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}

