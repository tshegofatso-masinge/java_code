import java.util.Stack;

public class revquestion32
{
   public static void main(String[] args)
   {
   Stack q1 = new Stack();
   q1.push(3*4);
   q1.push(7+8);
   q1.pop();
   q1.push(6*7);
   System.out.println(q1.peek());
   q1.pop();
   q1.push(9*3);
   }
}