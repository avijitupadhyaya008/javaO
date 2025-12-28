import java.util.Scanner;
public class javaif {
    public static void main(String[] args) {
        int number = 10;
        // if statement
        if (number > 0) {
            System.out.println("The number is positive.");
        }
    }
}

       import java.util.Scanner;

public class inputjavaif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter a number: ");
        int number = sc.nextInt();
        
        // if statement
        if (number > 0) {
            System.out.println("The number is positive.");
        } else if (number < 0) {
            System.out.println("The number is negative.");
        } else {
            System.out.println("The number is zero.");
        }

       