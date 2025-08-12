import java.util.*;
public class ques18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter year: ");
        int a = sc.nextInt();
        if(a%4==0 && a%100!=0){
            System.out.println(a + " is leap year");
        }else if(a%4==0 && a%100==0 && a%400==0) {
            System.out.println(a + " is leap year");
        }else {
            System.out.println(a + " is not leap year");
        }
    }
}
