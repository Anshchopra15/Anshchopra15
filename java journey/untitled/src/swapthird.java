import java.util.*;
public class swapthird {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First Number :");
        int a = sc.nextInt();
        System.out.println("Enter Second Number :");
        int b = sc.nextInt();
        int c = a;
        a = b;
        b = c;
        System.out.println("First Number :");
        System.out.println(a);
        System.out.println("Second Number :");
        System.out.println(b);
    }
}
