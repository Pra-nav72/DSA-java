
//FLOOR
// find the greatest element in an array smaller than or equal to target element
public class O2_FloorBinSearch {
    public static void main(String[] args) {
        int[] arr = { 2, 33, 52, 58, 62, 79 };
        int target = 11;
        int ans = search(arr, target);
        System.out.println(ans);

    }

    static int search(int[] arr, int target) {

        if (target < arr[0]) {
            return -1;
        }
        int end = arr.length - 1;
        int start = 0;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return arr[mid];
            } else if (arr[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return arr[end];
    }
}
