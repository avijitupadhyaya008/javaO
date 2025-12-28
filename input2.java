import java.util.Scanner;
class input_java_if  {
    public static void main(String[]args){
        Scanner ob = new Scanner(System.in);
        
        System.out.println("Enter first number: ");
        int a = ob.nextInt();
        
        System.out.println("Enter second number: ");
        int b = ob.nextInt();
        
        int sum = a + b;
        
        System.out.println("sum:" + sum);
        
        ob.close();
    }
}