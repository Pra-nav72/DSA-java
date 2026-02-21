#include <stdio.h>

int BinSearch(int array[], int size, int target){
    int low = 0;
    int high = size - 1;

    while (low <= high)
    {
        // must use this method to find mid
        int mid = low + (high - low) / 2;

        if (array[mid] == target)
        {
            return mid;
        }
        // since mid element is less, so low will be mid+1
        else if (array[mid] < target)
        {
            low = mid + 1;
        }
        //since the mid element is greater, so high will mid-1
        else{
            high = mid - 1;
        }   
    }
    
    return 0;
}


int main(int argc, char const *argv[])
{
    int arr[] = {1, 3, 12, 24, 46, 77, 100};
    int size = sizeof(arr) / sizeof(arr[0]);
    int target = 100;

    int result = BinSearch(arr, size, target);
    if (result == 0)
    {
        printf("Searched element %d is not found!", target);
    }
    else{
        printf("Element %d is at index [%d]", target, result);
    }
    
    return 0;
}
