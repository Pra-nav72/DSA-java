// Order Agnostic Binary Search : the BS is also search if the array
// is in ascending order or descending order.
public class O1_BinarySearch {
    public static void main(String[] args) {
        int[] arr = {-44, -1, 0, 2, 33, 99, 110};
        int[] revArr = {110, 99, 33, 2, 0, -1, -44};
        int target = 99;
        
        BinarySearch bs = new BinarySearch();
        int x = bs.search(target, arr);
        System.out.println("target "+ target + " is at "+ x);
        int y = bs.search(target, revArr);
        System.out.println("target "+ target + " in desc. is at "+ y);
    }
}

class BinarySearch{
    public int search(int target, int[] arr){
        int end = arr.length-1;
        int start = 0;
        
        // Check whether the array is in Ascending order or descending 
        boolean isAsc = arr[start] < arr[end];

        while (start<=end) {
            // 👇this will optimized for if mid value > range of int
            // the value of the mid will eventually same as (start+end) / 2
            int mid = start + (end-start) / 2;
            if (arr[mid] == target){
                return mid;
            }

            if (isAsc){
                if (arr[mid] < target){
                    start = mid+1;
                }
                else{
                    end = mid-1;
                }
            }
            else{
                if (arr[mid] < target){
                    end = mid-1;
                }
                else{

                    start = mid+1;
                }
            }
        }
        return -1;
    }
}