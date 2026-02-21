// find the first occurance of a number in a sorted array
//we will find using binary search


#include <stdio.h>

int Occurance(int array[], int size, int target)
{
    int low = 0;
    int high = size - 1;
    int result = -1;

    while (low <= high)
    {
        int mid = low + (high - low) / 2;

        if (array[mid] == target)
        {
            //differece b/w binary search code
            result = mid;
            high = mid - 1;
        }
        else if (array[mid] < target)
        {
            low = mid + 1;
        }
        else
        {
            high = mid - 1;
        }
    }

    return result;
}

int main(int argc, char const *argv[])
{
    int arr[] = {12, 23, 23, 23, 50, 67, 91, 91};
    int size = sizeof(arr) / sizeof(arr[0]);
    int target = 12;

    int result = Occurance(arr, size, target);

    if (result == -1)
    {
        printf("searched element does not found!");
    }
    else
    {
        printf("at index [%d]", result);
    }

    return 0;
}
