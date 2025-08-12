public class ques46 {
    public static void main(String[] args) {
        int[] numarray = arrayutility.arrayinput();
        int i = 0;
        int k = 0;
        int j = numarray.length - 1;
        float count=0;
        System.out.println("Array is :- ");
        System.out.print("{");
        while(k<numarray.length){
            System.out.print(" "+numarray[k]);
            k++;
        }
        System.out.println(" }");
        System.out.println();
        while (i < numarray.length & j >= 0) {
            if (numarray[i] == numarray[j]) {
                count++;
            }
            i++;
            j--;
        }
        if(count>=(numarray.length/2)){
            System.out.println("Array is palindrome");
        }
        else{
            System.out.println("Array is not palindrome");
        }
    }
}
