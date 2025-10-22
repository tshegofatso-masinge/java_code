import javax.swing.JOptionPane;

public class exampractice
{
   public static void main(String[] args)
   {
   int investedamt = Integer.parseInt(JOptionPane.showInputDialog("Please enter an investment amount"));
   JOptionPane.showMessageDialog(null,investedamt);
   int number;
   
   do
   {
      number = Integer.parseInt(JOptionPane.showInputDialog("Enter 1 to view your balance after a year"));
      if(number == 1)
      {
         JOptionPane.showMessageDialog(null,investedamt);
      }
         else if(number != 1 || number != 0)
         {
            JOptionPane.showMessageDialog(null,"Input is not valid");
         }
   }
   while(number != 0);
 }
 }
      