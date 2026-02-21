// rotate the given 2d-matrix by 90 degree.


public class O1_Matrix_2d {


    public static void rotated_matrix(int [][] arr){

        int m = arr.length;//length of row
        int n = arr[0].length;//length of column i.e. total element of a row

        //step 1: transpose of 2d array
        for (int i = 0; i < m; i++) {
            for (int j = i; j < n; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        //step 2: swap the columns
        for (int i = 0; i < m; i++) {
            int left_index = 0; //left column
            int right_index = n-1;  //right column

            while (left_index < right_index) {
                int temp = arr[i][left_index];
                arr[i][left_index] = arr[i][right_index];
                arr[i][right_index] = temp;

                left_index++;
                right_index--;
            }
        }
    }

    public static void printarr(int [][]arr){
        int m = arr.length;
        int n = arr[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j]+ " ");
            }
            System.out.println();
        }
    }


    public static void main(String[] args) {
        
        int [][]array = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        System.out.println("Before rotating:");
        printarr(array);

        rotated_matrix(array);
        // rotated_matrix(array);  ----> for 180 degree turn.

        System.out.println("after rotating:");
        printarr(array);
    }
}
