#include <stdio.h>
#include <stdlib.h>

struct node
{
    int data;
    struct node* next;
};

void ListTraverse(struct node* ptr){

    while (ptr != NULL)
    {
        printf("Elements: %d\n", ptr->data);
        ptr = ptr->next;
    }
    
}

int main(int argc, char const *argv[])
{
    struct node* head;
    struct node* second;
    struct node* third;

    // memory allocation for nodes in heap
    head = (struct node*) malloc(sizeof(struct node));
    second = (struct node*) malloc(sizeof(struct node));
    third = (struct node*) malloc(sizeof(struct node));

    //link 1st and 2nd
    head->data = 23;
    head->next = second;

    // lind 2nd and 3rd
    second->data = 52;
    second->next = third;

    //lind 3rd and 4th
    third->data = 12;
    third->next = NULL;

    ListTraverse(head);

    return 0;
}




// college program of singly linked list
// Single Linked list implementation in C

// #include <stdio.h>
// #include <stdlib.h>


// Creating a node


// struct node {
//   int value;
//   struct node *next;
// };

// // print the linked list value
// void printLinkedlist(struct node *p) {
//   while (p != NULL) {
//     printf("%d ", p->value);
//     p = p->next;
//   }
// }

// int main() {
//   // Initialize nodes
//   struct node *head;
//   struct node *one = NULL;
//   struct node *two = NULL;
//   struct node *three = NULL;

//   // Allocate memory
//   one = malloc(sizeof(struct node));
//   two = malloc(sizeof(struct node));
//   three = malloc(sizeof(struct node));

//   // Assign value values
//   one->value = 1;
//   two->value = 2;
//   three->value = 3;

//   // Connect nodes
//   one->next = two;
//   two->next = three;
//   three->next = NULL;

//   // printing node-value
//   head = one;
//   printLinkedlist(head);
// }