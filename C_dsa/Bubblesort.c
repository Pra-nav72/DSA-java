#include <stdio.h>

// sorting function
void BubbleSort(int array[], int size)
{

    for (int i = 0; i < size; i++)
    {
        for (int j = 0; j < size - i - 1; j++)
        {
            if (array[j] > array[j + 1])
            {
                int temp = array[j];
                array[j] = array[j + 1];
                array[j + 1] = temp;
            }
        }
    }
}


//printing array
void printarr(int array[], int size){
    for (int i = 0; i < size; i++)
    {
        printf(" %d ", array[i]);
    }
    
    printf("\n");
}

int main()
{
    int data[] = {1, 34, 45, 23, -8};

    // sizeof(data) == 20 divided by sizeof(data[0] == 4 bytes) will be 20 / 4
    int size = sizeof(data) / sizeof(data[0]);

    // calling Bubble sort function
    BubbleSort(data, size);

    printf("After sorting \n");

    //calling funtion to print array
    printarr(data, size);
    return 0;
}


