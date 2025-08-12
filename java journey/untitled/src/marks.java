import java.util.*;
public class marks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Either 1 or 0 :");
        int a = sc.nextInt();
            if (a==1) {
                do {
                    System.out.println("Enter Your Marks :");
                    int marks = sc.nextInt();
                    if (marks >= 90) {
                        System.out.println("This Is Good");
                    }
                    else if (marks >= 60) {
                        System.out.println("This Is Also Good");
                    }
                    else if (marks >= 0) {
                        System.out.println("This Is Good As Well Because Marks Dont Matter But Our Effort Does");
                    }
                } while (a==1);
            }
            if (a == 0) {
                System.out.println("Nothing To Show");
            }
            if (a != 0 || a!=1) {
                System.out.println("Invalid Choice");
            }
        }
    }
