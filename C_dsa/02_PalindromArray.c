
# include <stdio.h>

int main(int argc, char const *argv[])
{
    int array[] = {1, 2, 3, 3, 2, 1};
    int n = sizeof(array) / sizeof(array[0]);
    int flag = 0;

    for (int i = 0; i < n/2; i++)
    {
        if (array[i] != array[n-i-1])
        {
            flag = 1;
            break;
        }
    }
    
    if (flag == 0)
    {
        printf("it's a palindrome!");
    }
    else{printf("not a palindrome!");}
    
    return 0;
}
