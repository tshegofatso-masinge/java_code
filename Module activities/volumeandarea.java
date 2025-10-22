import javax.swing.JOptionPane;

public class volumeandarea
   {
      public static void main(String[] args)
      {
         int length;
         int width;
         String numstring1;
         String numstring2;
      
         numstring1 = JOptionPane.showInputDialog("Enter the width of the room");
         numstring2 = JOptionPane.showInputDialog("Enter the length of the room");
      
         width = Integer.parseInt(numstring1);
         length = Integer.parseInt(numstring2);
         
         int Perimeter= 2 * (length + width);
         int Area= length * width;
      
         JOptionPane.showMessageDialog(null, "Perimeter :" + Perimeter + "\nArea : " + Area);
         System.exit(0);
       }
   }    