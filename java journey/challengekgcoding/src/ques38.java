import java.util.*;
public class ques38 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number :- ");
        int n = sc.nextInt();
        int b = n;
        int num = 0;
        palindrome(n,num,b);
    }

    public static void palindrome(int n, int num , int b){
        while(n>0){
           int a = n%10;
           num = num*10 + a;
            n/=10;
        }
        if(num==b){
            System.out.println("no. is palindrome");
        }
        else {
            System.out.println("no. is not palindrome");
        }
    }
}
