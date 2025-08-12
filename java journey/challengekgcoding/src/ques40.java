public class ques40 {
    public static void main(String[] args) {
        int[] numarray = arrayutility.arrayinput();
        System.out.println("Sum Of An Array is :- ");
        int i = 0;
        int sum = 0;
        while(i< numarray.length){
            sum = sum + numarray[0] ;
            i++;
        }
        System.out.println(sum);
        System.out.println("Average Of An Array :- ");
        System.out.println(sum/numarray.length);
    }
}
