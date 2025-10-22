import javax.swing.JOptionPane;

public class revision7pg81
{
   public static void multiplesof(int b)
   {
     for(int a = 0; a <= 50 ; a++)
       {
       if((a % b) == 0)
       {
         System.out.println(a + " : Multiples of " + b);
       }
       else
       {
         System.out.println(a);
       }
       }
   }
     
    public static void main(String[] args)
    {
      String inputnum;
      
      inputnum = JOptionPane.showInputDialog(null,"Type a number");
      int c = Integer.parseInt(inputnum);
      multiplesof(c);
    }
}
