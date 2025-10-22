import javax.swing.JOptionPane;

public class mocktestcopilot1
{
   public static void main(String[] args)
   {
   String username = JOptionPane.showInputDialog("Enter username");
   String password = JOptionPane.showInputDialog("Enter password"); 
   
   if(username.equals("tron") && password.equals("abc123"))
   {
      //grant access
   }
   else
   {
      //do not grant access
   }
   }
}