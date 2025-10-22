import javax.swing.JOptionPane;

public class Decision
{
   public static void main(String[] args)
   {
   int counter = 0;
   
   while(counter <= 5)
   {
      int mark = Integer.parseInt(JOptionPane.showInputDialog("Please enter a mark"));
      if(mark >= 50 && mark <= 100)
      {
         System.out.println(mark + " is a pass");
      }
         else
         {
            System.out.println(mark + " is a fail");
         }
      counter++;
    }
    }
}