import java.util.*;
public class ques30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int n = sc.nextInt();
        System.out.println("Factorial of a Number is : ");
        int b = factorial(n);
        System.out.println(b);
    }

    public static int factorial(int n) {
        int fact = 1;
        for (int i = n ; i > 0; i--) {
            fact = fact*i;
        }
        return fact;
    }
}