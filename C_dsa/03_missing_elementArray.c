// given an array of natural number where a single digit is missing.
// find the missing number from the array.

// Ans. if a digit is missing in an array, then next no. will must added in
//      place of the missing one.
//      so, sum of natural num - sum of array element will give the missing digit.

# include<stdio.h>

int main(int argc, char const *argv[])
{
    // here 4 is missing
    int array[] = {1, 2, 3, 5, 6};

    // size of array is 5
    int n = sizeof(array) / sizeof(array[0]);


    // array should be 1, 2, 3, 4, 5 but in place of 4 we have next natural num
    // i.e. 6

    // that's why m = 5 + 1
    int m = n + 1;
    int sum_Array = 0;

    // adding all the elements of array
    for (int i = 0; i < n; i++)
    {
        sum_Array += array[i];
    }
    
    // finding sum of n elements, here it is 6
    int sum_natural_num = (m * (m + 1)) /2;

    printf("Missing no. is : %d", sum_natural_num - sum_Array);
    return 0;
}
