import javax.swing.JOptionPane;

public class practicemocktest3
{
   public static void main(String[] args)
   {
   int a;
   String inputnum;
   
   inputnum = JOptionPane.showInputDialog("Enter a number");
   a = Integer.parseInt(inputnum);
   
   if(a % 2 == 0)
   {
      System.out.println("This number is even");
   }
   else
   {
      System.out.println("This number is odd");
   }
   }
}