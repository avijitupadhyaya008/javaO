import java.util.Scanner;

// Matrix class — represents a matrix and its operations
class Matrix {
    private int rows;
    private int cols;
    private int[][] data;

    // Constructor
    Matrix(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        data = new int[rows][cols];
    }

    // Input method
    void inputMatrix() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter elements of " + rows + "x" + cols + " matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                data[i][j] = sc.nextInt();
            }
        }
    }

    // Display method
    void displayMatrix() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(data[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // Transpose method
    Matrix transpose() {
        Matrix transposed = new Matrix(cols, rows); // note: dimensions are swapped
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transposed.data[j][i] = data[i][j];
            }
        }
        return transposed;
    }
}

// Main class
public class TransposeMatrixOOP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        Matrix matrix = new Matrix(rows, cols);
        matrix.inputMatrix();

        System.out.println("\nOriginal Matrix:");
        matrix.displayMatrix();

        Matrix transposed = matrix.transpose();

        System.out.println("\nTransposed Matrix:");
        transposed.displayMatrix();
    }
}
