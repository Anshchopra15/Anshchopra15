import java.util.*;
public class ques27 {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int a = sc.nextInt();
        if((a&1)==1) {
            System.out.println(a + " is odd number");
        }
        else {
            System.out.println(a + " is even number");
        }
    }
}
