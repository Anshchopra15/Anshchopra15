import java.util.*;
public class fibonacii {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = 0;
        int b = 1;
        System.out.println(a);
        System.out.println(b);
        for (int i = 3; i <= n ; i++) {
            int sum = a+b;
            System.out.println(sum);
            a=b;
            b=sum;
        }
    }
}
