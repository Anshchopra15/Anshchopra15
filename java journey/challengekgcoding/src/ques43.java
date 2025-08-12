public class ques43 {
    public static void main(String[] args) {
        int[] numarray = arrayutility.arrayinput();
        System.out.println("Array Sorting Check Post");
        if(isdecreasing(numarray) || isincreasing(numarray)){
            System.out.println("Array is sorted");
        }
        else {
            System.out.println("Array is not sorted");
        }
        }

    public static boolean isdecreasing(int[] numarray){
        int i = 1;
        while(i<numarray.length){
            if(numarray[i]>numarray[i-1]){
                return false;
            }
            i++;
        }
        return true;
    }

    public static boolean isincreasing(int[] numarray){
        int i=1;
        while(i<numarray.length) {
            if (numarray[i] < numarray[i-1]) {
                return false;
            }
            i++;
        }
        return true;
        }
    }
