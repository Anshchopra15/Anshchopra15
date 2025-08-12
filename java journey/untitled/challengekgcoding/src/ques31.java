import java.util.*;
public class ques31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int num = sc.nextInt();
        System.out.println("Sum of digits is :");
        System.out.println(sumofdigits(num));
    }

    public static int sumofdigits(int num) {
        int sum = 0;
       for(int i=num ; i>0; i--){
           sum = sum + (num%10);
           num = num/10;
       }
       return sum;
    }
}
