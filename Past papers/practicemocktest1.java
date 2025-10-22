import javax.swing.JOptionPane;

public class practicemocktest1
{
   public static void main(String[] args)
   {
   int a;
   String inputname;
   String inputage;
   
   inputname = JOptionPane.showInputDialog("Hey what's your name?");
   inputage = JOptionPane.showInputDialog("And what's your age");
   
   a = Integer.parseInt(inputage);
   
   JOptionPane.showMessageDialog(null, "Hello " + inputname + ", you are " + a +  " years old!");
   System.exit(0);
   }
}
   
   