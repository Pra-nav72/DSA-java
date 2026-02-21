#include <stdio.h>

void selectionSort(int array[], int size)
{

    // 4, 1, 77, 34, 2
    for (int i = 0; i < size - 1; i++)
    {
        int small = i;
        for (int j = i + 1; j < size; j++)
        {

            if (array[small] > array[j])
            {
                small = j;
            }
        }
        int temp = array[small];
        array[small] = array[i];
        array[i] = temp;
    }
}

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
    int data[] = {4, 1, 77, 34, 2};
    int size = sizeof(data) / sizeof(data[0]);
    selectionSort(data, size);

    printf("After sorting");

    printarr(data, size);
    return 0;
}
