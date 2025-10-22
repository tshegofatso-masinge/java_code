import javax.swing.JOptionPane;

 public class whileloop
{   
   public static void main(String[] args)
   {
   String messageOut;
   String numberOut;
   
   messageOut = JOptionPane.showInputDialog("Type a message");
   numberOut = JOptionPane.showInputDialog("How many times must we display this?");
   
   int counter = Integer.parseInt(numberOut);
   int i = 1;
   
   while(i <= counter)
   {
      System.out.println(messageOut);
      i++;
    }
   }
}