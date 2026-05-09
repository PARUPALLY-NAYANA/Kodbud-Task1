import java.util.Scanner;
public class Calculator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double n1, n2;
        char o;
        System.out.print("Enter first number: ");
        n1 = sc.nextDouble();
        System.out.print("Enter an operator (+, -, *, /): ");
        o = sc.next().charAt(0);
        System.out.print("Enter second number: ");
        n2 = sc.nextDouble();
        switch(o){
            case '+':
                System.out.println("Result = " + (n1 + n2));
                break;
            case '-':
                System.out.println("Result = " + (n1 - n2));
                break;
            case '*':
                System.out.println("Result =" + (n1 * n2));
                break;
            case '/':
                if(n2 != 0)
                    System.out.println("Result = " + (n1 / n2));
                else
                    System.out.println("Enter! Division by zero.");
                break;
            default:
                System.out.println("Invalid operator!");
        }
        sc.close();
    }
}