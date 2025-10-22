import javax.swing.JOptionPane;

public class activity632
{
   public static void main(String[] args)
   {
     for(int a = 0; a <= 50 ; a++)
       {
       if((a % 4) == 0)
       {
         System.out.println(a + " : Multiple of 4");
       }
       else if ((a % 5) == 0)
       {
         System.out.println(a + " : Multiple of 5");
       }
       else
       {
         System.out.println(a);
       }
       }
   }
}  
