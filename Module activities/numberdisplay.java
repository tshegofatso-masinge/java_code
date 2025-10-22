import javax.swing.JOptionPane;

public class numberdisplay
{
   public static void main(String[] args)
   {
   double num1 = 1;
   double num2 = 4;
   double num3 = 6;
   
   JOptionPane.showMessageDialog(null,num1);
   JOptionPane.showMessageDialog(null,num2);
   JOptionPane.showMessageDialog(null,num3);
   
   double temp = num1;
   num1 = num2;
   num2 = num3;
   num3 = temp;
   
   JOptionPane.showMessageDialog(null,num1);
   JOptionPane.showMessageDialog(null,num2);
   JOptionPane.showMessageDialog(null,num3);
   System.exit(0);
   }
}
      