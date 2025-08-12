import java.util.*;
public class ques29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of times a sum will occur: ");
        int n = sc.nextInt();
        System.out.println("sum of odd numbers is: ");
        int sum = 0;
        for (int i=1 ; i<=2*n-1 ; i=i+2) {
            sum = sum + i;
        }
            System.out.println(sum);
    }
}
