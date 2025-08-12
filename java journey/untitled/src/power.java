import java.util.*;
public class power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Exponent :");
        int exp = sc.nextInt();
        System.out.println("Enter Power :");
        int pow = sc.nextInt();
        int s = exp;
        for (int i = 2; i <= pow; i++) {
                exp = s * exp;
        }
        System.out.println("Answer is:");
        System.out.println(exp);
        }
    }
