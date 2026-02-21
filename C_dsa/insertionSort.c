# include<stdio.h>

void insertionSort(int array[], int size){

    for (int i = 1; i < size; i++)
    {
        for (int j = i; j > 0; j--)
        {
            
            if (array[j] < array[j-1])
            {
                int temp = array[j];
                array[j] = array[j-1];
                array[j-1] = temp;
            }
            else{break;}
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
    int data[] = {1, 10, 0, 78, -3};
    int size = sizeof(data) / sizeof(data[0]);
    insertionSort(data, size);

    printf("After sorting");

    printarr(data, size);
    return 0;
}
