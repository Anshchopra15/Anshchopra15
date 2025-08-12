import java.util.*;
public class ques35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter No. - ");
        int a = sc.nextInt();
        System.out.println("Reverse of a number is - ");
        int num = 0;
        System.out.println(reverse(a,num));
    }

    public static int reverse(int a , int num) {
        while (a > 0) {
        int b = a%10;
       num = (num*10)+b;
        a /= 10;
        }
        return (num);
    }
    }