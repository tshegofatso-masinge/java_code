import javax.swing.JOptionPane;

public class exerciseredo
{
   public static void addNums(int a)
   {
      for(int b = 0; b <= 50; b++)
      {
         System.out.print(b);
         if(b % a == 0)
         {
            System.out.println(" Multiple of " + a);
         }
         else
         {
            System.out.println();
         }
      }
   }
   public static void main(String[] args)
   {
     int a = Integer.parseInt(JOptionPane.showInputDialog("Please enter a number"));
     addNums(a);
     System.exit(0);
   }
}