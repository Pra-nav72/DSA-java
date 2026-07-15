import java.util.Stack;
class Equal{
    public int MakeEqualStack(Stack<Integer>s1, Stack<Integer>s2, Stack<Integer>s3, int h1, int h2, int h3){
        // code will be in loop if h1, h2 & h3 has no equal condition
        // NEED OPTIMIZATION
        while (h1 != h2 && h2 != h3) {
            if(h1 != h2 && h1>h2){
                h1 -= s1.pop();
            }
            if(h2 != h3 && h2 > h3){
                h2 -= s2.pop();
            }
            if(h1 != h3 && h3> h1){
                h3 -= s3.pop();
            }
        }
        return h1;
    }
}
public class EqualStack {
    

    public static void main(String[] args) {
        Stack<Integer> s1 = new Stack<>();
        Stack<Integer> s2 = new Stack<>();
        Stack<Integer> s3 = new Stack<>();
        s1.push(1);
        s1.push(1);
        s1.push(1);
        s1.push(2);
        s1.push(1);
        s1.push(3);

        s2.push(2);
        s2.push(3);
        s2.push(1);
        s2.push(4);

        s3.push(1);
        s3.push(1);
        s3.push(4);
        s3.push(1);
        s3.push(1);

        Equal eq = new Equal();
       int x = eq.MakeEqualStack(s1, s2, s3, 9, 10, 8);
       System.out.println("The height will be equal at: "+x);
    }
}
