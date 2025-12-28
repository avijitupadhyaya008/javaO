
import java.util.Scanner;

class Matrix {
    private double[][] mat;
    private int n;

    // Constructor
    Matrix(int n) {
        this.n = n;
        mat = new double[n][n];
    }

    // Input method
    void inputMatrix() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter elements of " + n + "x" + n + " matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = sc.nextDouble();
            }
        }
    }

    // Display method
    void displayMatrix() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%8.3f ", mat[i][j]);
            }
            System.out.println();
        }
    }

    // Get minor matrix
    private double[][] getCofactor(int p, int q) {
        double[][] temp = new double[n - 1][n - 1];
        int i = 0, j = 0;
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                if (row != p && col != q) {
                    temp[i][j++] = mat[row][col];
                    if (j == n - 1) {
                        j = 0;
                        i++;
                    }
                }
            }
        }
        return temp;
    }

    // Recursive determinant
    double determinant(double[][] matrix, int size) {
        if (size == 1)
            return matrix[0][0];

        double det = 0;
        int sign = 1;

        for (int i = 0; i < size; i++) {
            det += sign * matrix[0][i] * determinant(getCofactor(0, i), size - 1);
            sign = -sign;
        }
        return det;
    }

    // Adjoint of matrix
    double[][] adjoint() {
        double[][] adj = new double[n][n];
        if (n == 1) {
            adj[0][0] = 1;
            return adj;
        }

        int sign;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                double[][] temp = getCofactor(i, j);
                sign = ((i + j) % 2 == 0) ? 1 : -1;
                adj[j][i] = sign * determinant(temp, n - 1);
            }
        }
        return adj;
    }

    // Inverse of matrix
    Matrix inverse() {
        double det = determinant(mat, n);
        if (det == 0) {
            System.out.println("Inverse does not exist (Determinant = 0)");
            return null;
        }

        double[][] adj = adjoint();
        Matrix inv = new Matrix(n);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                inv.mat[i][j] = adj[i][j] / det;
            }
        }
        return inv;
    }
}

public class matrix_inverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of square matrix: ");
        int n = sc.nextInt();

        Matrix matrix = new Matrix(n);
        matrix.inputMatrix();

        System.out.println("\nOriginal Matrix:");
        matrix.displayMatrix();

        Matrix inverse = matrix.inverse();
        if (inverse != null) {
            System.out.println("\nInverse Matrix:");
            inverse.displayMatrix();
        }
    }
}