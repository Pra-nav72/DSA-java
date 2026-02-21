package Arrays;
/*
 * you will be given an array. you have to remove the even integers and 
 * return the array of an odd integers.
 */

class EvenIntegers{
    //printing arrays
    public void printArray(int[] array){
        for (int i : array) {
            System.out.println(i);
        }
    }

    //to remove even no. of the array and return an array[] of odd integers.
    public int[] removeEvenIntegers(int[] arr){
        int oddCount=0;

        //counting the no. of odd integers for creating new array of the same size
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                oddCount++;
            }
        }

        //creating new array of size equals to no. of odd integers
        int[] arr1 = new int[oddCount];
        int idx=0;

        //traversing the array again and storing the odd one in new array
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                arr1[idx] = arr[i];
                idx++; 
            }
        }
        return arr1;
    }
}
public class q1_Array {
    public static void main(String[] args) {
        
        int[] array = {1, 44, 2, 12, 3, 11, 45};
        EvenIntegers EI = new EvenIntegers();
        int[] a1 = EI.removeEvenIntegers(array);
        EI.printArray(a1);


        
    }
}
