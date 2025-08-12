import java.util.*;
public class reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Three Digit Number : ");
        int n = sc.nextInt();
        System.out.println("Reverse of a Number :");
        System.out.print(n%10);
        System.out.print((n/10)%10);
        System.out.print(n/100);
    }
}
