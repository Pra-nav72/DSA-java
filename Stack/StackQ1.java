
import java.util.Stack;
class MyStack{
    Stack<Integer> ms = new Stack<>();
    Stack<Integer> minS = new Stack<>();

    public void push(int value){
        if (ms.isEmpty() || ms.peek() > value) {
            minS.push(value);
        }
        ms.push(value);
    }

    public void pop(){
        if(ms.peek() == minS.peek()){
            minS.pop();
            ms.pop();
        }
        else{

            ms.pop();
        }
    }

    public int getMin(){
        return minS.peek();
    }

    public void display(){
        System.out.println(ms);

    }

}

public class StackQ1 {
    public static void main(String[] args) {
        MyStack mss = new MyStack();
        mss.push(8);
        System.out.println("min " + mss.getMin());
        mss.push(2);
        System.out.println("min " +mss.getMin());
        
        mss.push(5);
        System.out.println("min " +mss.getMin());
        mss.push(1);
        System.out.println("min " +mss.getMin());
        mss.pop();
        System.out.println("min " +mss.getMin());
        mss.display();
    }
}
