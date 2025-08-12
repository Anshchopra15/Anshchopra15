import java.util.*;
public class ques42 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numarray = arrayutility.arrayinput();
        int min = Integer.MAX_VALUE;
        int i =0 ;
        while(i<numarray.length){
            if(min>numarray[i]){
                min=numarray[i];
            }
            i++;
        }

        i = 0;
        int max = Integer.MIN_VALUE;
        while(i<numarray.length){
            if(max<numarray[i]){
                max=numarray[i];
            }
            i++;
        }
        System.out.println("MAX VALUE IS :- " + max );
        System.out.println("MIN VALUE IS :- " + min);
    }
}
