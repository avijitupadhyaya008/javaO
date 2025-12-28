import java.util.Scanner;

// Class to represent a Matrix
class Matrix {
    private int rows;
    private int cols;
    private int[][] data;

    // Constructor
    public Matrix(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        data = new int[rows][cols];
    }

    // Method to input matrix elements
    public void input(Scanner sc) {
        System.out.println("Enter elements of " + rows + "x" + cols + " matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                data[i][j] = sc.nextInt();
            }
        }
    }

    // Method to multiply two matrices
    public Matrix multiply(Matrix other) {
        if (this.cols != other.rows) {
            System.out.println("Matrix multiplication not possible! Columns of first != Rows of second.");
            return null;
        }

        Matrix result = new Matrix(this.rows, other.cols);

        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < other.cols; j++) {
                for (int k = 0; k < this.cols; k++) {
                    result.data[i][j] += this.data[i][k] * other.data[k][j];
                }
            }
        }

        return result;
    }

    // Method to display the matrix
    public void display() {
        System.out.println("Matrix (" + rows + "x" + cols + "):");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(data[i][j] + "\t");
            }
            System.out.println();
        }
    }
}

// Main class
public class matrix_multi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input for first matrix
        System.out.print("Enter rows and columns of first matrix: ");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        Matrix m1 = new Matrix(r1, c1);
        m1.input(sc);

        // Input for second matrix
        System.out.print("Enter rows and columns of second matrix: ");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();
        Matrix m2 = new Matrix(r2, c2);
        m2.input(sc);

        // Multiply matrices
        Matrix result = m1.multiply(m2);

        // Display results
        System.out.println("\nFirst Matrix:");
        m1.display();
        System.out.println("\nSecond Matrix:");
        m2.display();

        if (result != null) {
            System.out.println("\nResultant Matrix (Multiplication):");
            result.display();
        }

        sc.close();
    }
}