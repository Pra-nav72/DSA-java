package Arrays;
//return the minimum value of the array

//already assuming array[0] is minimum. if any other value is smaller than array[0]
//then that will become the minimum value.
class MinValue{
    public int minValueArray(int[] array){
        int min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }
        return min;
    }
}

public class q3_Array {
    public static void main(String[] args) {
        int[] arr = {1, 34, 45, 56, 34, 23};
        MinValue mv = new MinValue();
        int minimum =mv.minValueArray(arr);
        
        System.out.println("minimum value is: "+minimum);
    }

}
