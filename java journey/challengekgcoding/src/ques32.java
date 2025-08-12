import java.util.*;

import static java.lang.System.exit;

public class ques32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First Number : ");
        int a = sc.nextInt();
        System.out.println("Enter Second Number : ");
        int b = sc.nextInt();
        System.out.println("Lcm is : ");
        System.out.println(lcm(a,b));
    }

    public static int lcm(int a,int b) {
        int lcm = 0;
        for(int i=2 ; i<=a && i<=b; i++) {
          if(a%i==0 && b%i==0) {
              lcm = i;
              break;
          }
          else {
              lcm = 1;
          }
        }
        return lcm;
    }
}
