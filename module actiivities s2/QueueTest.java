import java.util.Queue;
import java.util.LinkedList;

public class QueueTest
{
   public static void main(String[] args)
   {
   Queue q1 = new LinkedList();
   q1.add("Jim");
   q1.add("Sam");
   q1.add("Jon");
   q1.remove();
   System.out.println(q1.peek());
   q1.add("Tom");
   q1.add("Tim");
   q1.remove();
   q1.remove();
   q1.remove();
   q1.remove();
   }
}