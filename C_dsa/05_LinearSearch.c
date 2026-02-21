#include <stdio.h>

//searching
void LSearch(int array[], int size, int num)
{
    int idx = -1;
    for (int i = 0; i < size; i++)
    {
        if (num == array[i])
        {
            printf("at index [%d]", i);
            idx = 1;
            break;
        }
    }
    if (idx == -1)
    {
        printf("Searched element not found!");
    }
}

int main(int argc, char const *argv[])
{
    int arr[] = {12, 2, 5, 6, 55, 9, 32};
    int Target_Num = 5;
    int size = sizeof(arr) / sizeof(arr[0]);

    LSearch(arr, size, Target_Num);
    return 0;
}
