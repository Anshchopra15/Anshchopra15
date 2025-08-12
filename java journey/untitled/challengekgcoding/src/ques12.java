import java.util.*;
public class ques12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter principal: ");
        int p = sc.nextInt();
        System.out.println("enter time: ");
        int t = sc.nextInt();
        System.out.println("enter rate of interest: ");
        int r = sc.nextInt();
        System.out.println("simple interest: " + (float)(p*t*r)/100);
    }
}
