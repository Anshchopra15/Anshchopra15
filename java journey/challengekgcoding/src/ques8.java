import java.util.*;
public class ques8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter first number: ");
        int a = input.nextInt();
        System.out.println("enter second number: ");
        int b = input.nextInt();
        int sum = a+b;
        int sub = a-b;
        int mul = a*b;
        int div = a/b;
        int rem = a%b;
        System.out.println("addition is:" + sum + "\nsubtraction is:" + sub + "\nmultiplication is:" + mul + "\ndivision is:" + div + "\nremainder is:" + rem );
    }
}
