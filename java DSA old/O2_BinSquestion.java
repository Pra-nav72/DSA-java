

// CEILING
// find the smallest element in an array greater than or equal to target element.

public class O2_BinSquestion {
    public static void main(String[] args) {
        int[] arr = { 2, 33, 52, 58, 62, 79 };
        int target = 54;
        int ans = search(arr, target);
        System.out.println(ans);

    }

    static int search(int[] arr, int target) {

        if (target > arr[arr.length - 1]) {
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
        return arr[start];
    }
}
