import java.util.*;
public class ques14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter temp. in fahrenheit: ");
        int f = sc.nextInt();
        double c = (f-32)*5.0f/9.0f;
        System.out.println(c);
        System.out.println("after conversion temp. in celcius: " + c);
    }
}
