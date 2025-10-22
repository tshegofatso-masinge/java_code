import java.util.Stack;

public class StackTest
{
   public static void main(String[] args)
   {
   Stack s1 = new Stack();
   s1.push("Book A");
   s1.push("Book B");
   s1.push("Book C");
   s1.push("Book D");
   s1.push("Book E");
   s1.pop();
   System.out.println(s1.peek());
   s1.pop();
   s1.pop();
   System.out.println(s1.peek());
   }
}

   