import java.util.*;
public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Three Digit Number : ");
        int n = sc.nextInt();
        if (n%10 == n/100) {
            System.out.println("Number is Palindrome");
        }else {
            System.out.println("Not Palindrome");
        }
    }
}
