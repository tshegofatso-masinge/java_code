import javax.swing.JOptionPane;

public class practicemocktest2
{
   public static void main(String[] args)
   {
   String inputnum1;
   String inputnum2;
   int a;
   int b;
   
   inputnum1 = JOptionPane.showInputDialog("Type a number");
   inputnum2 = JOptionPane.showInputDialog("Type another number");
   
   a = Integer.parseInt(inputnum1);
   b = Integer.parseInt(inputnum2);
   
   System.out.println( a + b + "\n" + a * b + "\n" + a / b);
   }
}