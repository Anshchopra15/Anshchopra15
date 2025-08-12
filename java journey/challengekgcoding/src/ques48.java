import java.util.*;
public class ques48 {
    public static void main(String[] args) {
        System.out.println("Enter Array :- ");
        int[][] numarray = array2Dutility.array2dinput();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number You Want To Find :- ");
        int n = sc.nextInt();
        int count = 0;
        int i = 0;
        while(i<numarray.length){
            int j = 0;
            while(j<numarray[i].length){
                if(numarray[i][j]==n){
                    count++;
                }
                j++;
            }
            i++;
        }
        if(count==0){
            System.out.println("Number Is Not Found");
        }
        else {
            System.out.println("Number Is Found");
        }
    }
}
