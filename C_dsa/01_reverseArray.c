#include <stdio.h>

// printing array
void printarr(int array[], int size)
{
    for (int i = 0; i < size; i++)
    {
        printf(" %d ", array[i]);
    }

    printf("\n");
}

int main()
{
    int array[] = {1, 34, 44, 6, 7};
    int n = sizeof(array) / sizeof(array[0]);

    for (int i = 0; i < n / 2; i++)
    {
        int temp = array[i];
        array[i] = array[n - i - 1];
        array[n - i - 1] = temp;
    }

    printf("reversing of an array is: ");
    printarr(array, n);
    return 0;
}
