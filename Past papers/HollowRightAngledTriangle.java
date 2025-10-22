import javax.swing.JOptionPane;

public class HollowRightAngledTriangle
{
   public static void main(String[] args)
   {
   String characterchoice = JOptionPane.showInputDialog("Please enter a character of your choice");
   System.out.println("YOU HAVE ENTERED THE CHARACTER " + characterchoice);
   int heightdepth = Integer.parseInt(JOptionPane.showInputDialog("Please enter a depth/height"));
   
   for(int a = 0; a <= heightdepth; a++)
   {
      for(int b = 0; b <= a; b++)
      {
         if(b == 0 || b == a || b == heightdepth)
         {
            System.out.print(characterchoice);
         }
         else
         {
            System.out.print(" ");
         }
      }
      System.out.println();
   }
   }
}