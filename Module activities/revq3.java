import javax.swing.JOptionPane;

public class revq3
{
   public static void main(String[] args)
   {
   String userinputString;
   int userinput = 0;
   int total = 0;
   
   total = total + userinput/2;
   while( userinput != -99)
   {
      userinputString = JOptionPane.showInputDialog("Type a number\nType -99 to finish");
      userinput = Integer.parseInt(userinputString);
   }
   JOptionPane.showMessageDialog(null,"The total is: " + total);
   System.exit(0);
   }
}