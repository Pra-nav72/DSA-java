
class Stack <T>{
     int size;
     T[] arr;
     int top;

    @SuppressWarnings("unchecked")
    public Stack(int size){
        this.size = size;
        arr = (T[]) new Object[size];
        top = -1;
    }
    public String toString(){
        return arr + " " + size + " " + top;
    }

    public boolean isEmpty(){
        return top==-1;
    }

    public boolean isFull(){
        return top== arr.length-1;
    }

    public void push(T val){
        if(isFull()){
            System.out.println("Stack overflow");
            return;
        }
        arr[++top] = val;
    }

    public T pop(){
        if(isEmpty()){
            System.out.println("Stack Underflow");
            return null;
        }
        return arr[top--];
    }

    public void display(){
        if(isEmpty()){
            System.out.println("Empty Stack");
        }
        for(int i = top; i>=0; i--){
            System.out.println(arr[i]);
        }
    }

    public T peek(){
        if(!isEmpty()){
            return arr[top];
        }
        return null;
    }
}
public class genericStack {
    public static void main(String[] args) {
        Stack <String> stack = new Stack<>(5);

        stack.push("A");
        stack.push("e");
        stack.push("u");
        stack.display();
        System.out.println(stack.pop());
        System.out.println(stack.pop());
    }
    
}