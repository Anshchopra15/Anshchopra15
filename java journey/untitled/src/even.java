import java.util.*;
public class even {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number:");
        int n = sc.nextInt();
        if (n%2==0) {
            System.out.println("Number Is Even");
        } else {
            System.out.println("Number Is Odd");
        }
    }
}
