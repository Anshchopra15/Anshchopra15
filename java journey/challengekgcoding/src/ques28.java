import java.util.*;
public class ques28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter  a number: ");
        int a = sc.nextInt();
        System.out.println("Multiplication table of number is : ");
        for (int i=1 ; i<=10 ; i++) {
            System.out.println(a + " * " + i + " = " + a*i);
        }
    }
}
