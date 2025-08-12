import java.util.*;
public class ques34 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number : ");
        int num = sc.nextInt();
        prime(num);
    }

    public static void prime(int num) {
        int count=0;
        for(int i=2 ; i<num ; i++) {
            if (num % i == 0) {
                count++;
            }
        }
            if(count!=0 || num==1 || num==0){
                System.out.println("Number Is Not Prime");
            }else {
                System.out.println("Number Is Prime");
            }
        }
    }

