import java.util.*;
public class ques36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter numbers of fibonacci series - ");
        int n = sc.nextInt();
        System.out.println("Fibonacci series is :- ");
        fibonacci(n);
    }

    public static void fibonacci(int n) {
        int a=0;
        int b=1;
        for(int i=0 ; i<n ; i++) {
            int c = a+b;
            System.out.println(a);
            a = b;
            b = c;
        }
    }
}
