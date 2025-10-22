import javax.swing.JOptionPane;

public class activity73q1w2
{
   public static int _addnums(int a, int b)
   {
      int sum;
      sum = a + b;
      return sum;
   }
   
   public static void main(String[] args)
   {
      int total;
      total = _addnums(3,2);
      int a;
      
      a = total *15;
      JOptionPane.showMessageDialog(null,a);
   }
}