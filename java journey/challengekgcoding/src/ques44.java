import java.util.*;
public class ques44 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numarray = arrayutility.arrayinput();
        System.out.println("Array is :- ");
        System.out.print("{");
        int i = 0;
        while(i<numarray.length){
            System.out.print(" "+numarray[i]);
                    i++;
        }
        System.out.println(" }");

        System.out.println("Enter an element you want to remove :- ");
        int n = sc.nextInt();
        System.out.println("New Array Is :- ");
        i = 0;
        System.out.print("{");
        while(i<numarray.length){
            if(numarray[i]==n){
                i++;
                continue;
            }
            System.out.print(" "+numarray[i]);
            i++;
        }
        System.out.println(" }");
    }
}
