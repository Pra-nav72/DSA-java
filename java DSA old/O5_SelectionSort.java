// Selection Sort: in this, we select an element and put it at correct index.
// E.G. we take the largest element in array and swap it with the last index element.
// {2, 99, 31, 78, 4} ---> {2, 4, 31, 78, 99} here 99 swapped with 4

import java.util.Arrays;

public class O5_SelectionSort {
    public static void main(String[] args) {
        int[] arr = {20, 88, 14, 0, 51, 19, -31};
        
        SelectionSort(arr);

        //printing the arrays
        System.out.println(Arrays.toString(arr));
    }

    public static void SelectionSort(int[] arr) {
        
        for (int i = 0; i < arr.length; i++) {
            int last = arr.length - i - 1;
            
            //get the max element's index of the array
            int maxIndex = getMaxIndex(arr, 0, last);

            //calling swap method
            swap(arr, maxIndex, last);
        }
    }

    //swap() 
    static void swap(int[] arr, int start, int second){
        int temp = arr[start];
        arr[start] = arr[second];
        arr[second] = temp;
    }


    static int getMaxIndex(int[] arr, int start, int last) {
        int max = start;
        for (int i = start; i <= last; i++) {
            if (arr[max] < arr[i]) {
                max = i;
            }
        }
        return max;
    }

}
