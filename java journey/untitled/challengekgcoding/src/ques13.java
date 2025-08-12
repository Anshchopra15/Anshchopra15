import java.util.*;
public class ques13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter principal: ");
        int p = sc.nextInt();
        System.out.println("enter time: ");
        int t = sc.nextInt();
        System.out.println("enter rate of interest: ");
        float r = sc.nextFloat();
        System.out.println("compound interest: " + p* Math.pow((1+(r/100.0f)),t));
    }
}
