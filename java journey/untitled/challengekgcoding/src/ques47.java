public class ques47 {
    public static void main(String[] args) {
        System.out.println("Enter Sorted Arrays ");
        int[] arr1 = arrayutility.arrayinput();
        int[] arr2 = arrayutility.arrayinput();
        System.out.println("Merged Sorted Array Is :- ");
        int newsize = arr1.length + arr2.length;
        int[] numarray = new int[newsize];
        int i = 0;
        int j = 0;
        int k = 0;
        while(i< arr1.length || j< arr2.length){
            int n = k;
            if(j==arr2.length || (i<arr1.length && arr1[i]<arr2[j])){
                numarray[k]=arr1[i];
                i++;
               n++;
            }
            else{
                numarray[k]=arr2[j];
                j++;
               n++;
            }
            System.out.print(" "+ numarray[k]);
        }
        }
    }
