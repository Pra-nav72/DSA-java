#include <stdio.h>
#include <stdlib.h>

int array(int size){
    int arr[size];
 
    for (int i = 0; i < size; i++)
    {
        scanf("at index[%d]: %d", i, &arr[i]);
    }
    return arr;
    
}

int main(int argc, char const *argv[])
{
    int num, size;
    printf("Enter the number to find its square root: ");
    scanf("%d", &num);

    printf("Enter the size of array: ");
    scanf("%d", &size);

    //function calling
    int arr = array(size);
    return 0;
}
