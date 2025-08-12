import java.util.*;
public class ques41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numarray = arrayutility.arrayinput();
        System.out.println("Enter element whose occurence you want to know :-");
        int n = sc.nextInt();
        System.out.println("occurence of element " + n + " in array :- ");
        int i = 0;
        int count = 0;
        while (i < numarray.length) {
            if (numarray[i]==n){
                count++;
            }
            i++;
        }
        System.out.println(count);
    }
}
