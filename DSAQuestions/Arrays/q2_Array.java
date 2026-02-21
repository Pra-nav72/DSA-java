package Arrays;
/*
 * you will be given an array you have return the array after reversing it.
 */
class ReverseArray{

    //printing arrays
    public void printArray(int[] array){
        for (int i : array) {
            System.out.print(i +" ");
        }
    }
    //reversing an array using two pointers at index=0 & index=arr.length-1
    //after each iteration the min. value increment while max. value will decrement.
    public int[] reverseArray(int[] arr){
        int min=0;
        int max=arr.length-1;
        while (min<max) {
            int temp = arr[min];
            arr[min] = arr[max];
            arr[max] = temp;

            min++;
            max--;
        }
        return arr;
    }
}
public class q2_Array {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0};
        ReverseArray ra = new ReverseArray();
        int[] a1 = ra.reverseArray(arr);
        ra.printArray(a1);
    }
    
}
