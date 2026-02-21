// Bubble sort: in this we compare the adjacent element.
// i.e. if the first element is greater than the second element then SWAP it.
// if the first element is smaller than the second one, then compare the second with 3rd one.
// With the first PASS, the larget element come in the end.
// Similarly, after the 2nd PASS, the 2nd element come in the 2nd last place.And so on.
//it is also known as SINKING SORT / EXCHANGE SORT.4

public class O3_bubbleSort {

    static void Bubble(int[] array) {

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {

                if (array[j] > array[j + 1]) {
                    
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }

        // printing arrays
        for (int i : array) {
            System.out.print(i + " ");
        }
    }

    public static void main(String[] args) {
        int[] arr = {12, 33, 15, 22, 63, 0, 22};
        // int size = arr.length;

        //calling function
        Bubble(arr);
    }
}
