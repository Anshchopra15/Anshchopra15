import java.util.*;
public class ques37 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number :- ");
        int count = 0;
        int n = sc.nextInt();
        int b = n;
        int d = b;
        int num2 = digit(n , count);
        int c = 0;
        armstrong(b,num2,c,d);
        }

        public static int digit(int n , int count){
        while(n>0){
            n = n/10;
            count++;
        }
        return(count);
        }

        public static int power(int num1 , int num2){
        int result = 1;
        for(int i = 0 ; i<num2 ; i++) {
             result = result * num1;
        }
        return(result);
        }

        public static void armstrong(int b , int num2 , int c , int d){
        while(b>0) {
           int a = b%10;
            b /= 10;
             c = c + power(a,num2);
        }
        if(c==d){
            System.out.println("no. is armstrong");
        }
        else {
            System.out.println("no. is not armstrong");
        }
        }
    }
