import java.util.*;
public class ques33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First Number : ");
        int a = sc.nextInt();
        System.out.println("Enter Second Number : ");
        int b = sc.nextInt();
        System.out.println("Greatest Common Divisor is : ");
        System.out.println(gcd(a,b));
    }

    public static int gcd(int a, int b){
        int gcd=0;
        for(int i=a ; i>0 ; i--){
            if(a%i==0 && b%i==0){
                gcd = i;
                break;
            }
            else if (a>b){
                gcd = a;
            }
            else {
                gcd = b;
            }
        }
        return gcd;
    }
}
