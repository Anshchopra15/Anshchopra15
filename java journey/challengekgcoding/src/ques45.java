public class ques45 {
    public static void main(String[] args) {
        int[] numarray = arrayutility.arrayinput();
        System.out.println("Array is :- ");
        int i = 0;
        System.out.print("{");
        while (i < numarray.length) {
            System.out.print(" " + numarray[i]);
            i++;
        }
        System.out.println(" }");
        System.out.println("Reverse of an array is :- ");
        i = numarray.length-1;
        System.out.print("{");
        while (i >= 0) {
            System.out.print(" " + numarray[i]);
            i--;
        }
        System.out.print(" }");
    }
        }
