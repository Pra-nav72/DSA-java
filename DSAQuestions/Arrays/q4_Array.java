package Arrays;
/*
 * you have to return the second largest value inside the given array.
 * Constraint:: array should must contain at a second largest number.
 */
class SecLvalue{
    public int getValue(int[] array){
        //taking min. value of int in java
        int max = Integer.MIN_VALUE;
        int secMax = Integer.MIN_VALUE;

        for (int i = 0; i < array.length; i++) {
            if (array[i] > max) {
                secMax = max;
                max = array[i];
            }
            else if (array[i] > secMax && array[i] != max) {
                secMax=array[i];
            }
        }
        return secMax;
    }
}

public class q4_Array {
    public static void main(String[] args) {
        int[] arr = {1, 9, 0, 7, 10};
        SecLvalue slv = new SecLvalue();
        int value = slv.getValue(arr);
        System.out.println("second largerst value is: "+value);
    }
}
