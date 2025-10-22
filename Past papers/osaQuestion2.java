import javax.swing.JOptionPane;

public class osaQuestion2
{
   public static void main(String[] args)
   {
   int heightbase = Integer.parseInt(JOptionPane.showInputDialog("Enter height/base of the Triangle"));
   System.out.println("You have Entered The Height/Depth/Base Of 10");
   
   for(int a = 0; a <= heightbase; a++)
     {
         for(int b = 0; b < a; b++)
         {
            System.out.print(b);
         }
      System.out.println();
     }
   }
}
      
   