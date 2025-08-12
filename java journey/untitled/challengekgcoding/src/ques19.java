import java.util.*;
public class ques19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter marks of 5 subjects out of 100: ");
        float a = sc.nextFloat();
        float b = sc.nextFloat();
        float c = sc.nextFloat();
        float d = sc.nextFloat();
        float e = sc.nextFloat();
        double p = (a+b+c+d+e)*100.0/500.0;
        System.out.println("percentage is " + p + "%");
        if(p>=90) {
            System.out.println("A Grade");
        }else if(p>=75){
            System.out.println("B Grade");
        }else if(p>=60) {
            System.out.println("C Grade");
        }else if(p>=30) {
            System.out.println("D Grade");
        }else {
            System.out.println("E Grade");
        }
    }
}
