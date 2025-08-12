import java.util.*;
public class ques39 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows or columns :- ");
        int n = sc.nextInt();
        System.out.println("Print Reverse Right Half Pyramid :- ");
        reversepyramid(n);
        System.out.println("Print Right Half Pyramid :- ");
        pyramid(n);
        System.out.println("Print Left Half Pyramid :- ");
        leftpyramid(n);
    }

    public static void reversepyramid(int n){
        for(int i=0 ; i<n ; i++){
            for(int j=n; j>i ; j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void pyramid(int n){
        for(int i=0 ; i<n ; i++){
            for(int j=0 ; j<=i ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void leftpyramid(int n){
        for(int i=1 ; i<=n ; i++) {
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }
            for(int j=1 ; j<= i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}


