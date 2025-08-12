import java.util.*;
public class ques20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your age: ");
        int a = sc.nextInt();
        if(a<=13){
            System.out.println("Child");
        }else if(a<=20){
            System.out.println("Teen");
        }else if(a<=60){
            System.out.println("Adult");
        }else{
            System.out.println("Senior");
        }
    }
}
