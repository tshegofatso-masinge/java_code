import javax.swing.JOptionPane;

public class booleanequations
{
   public static void main(String[] args)
   {
      int mark;
      String Grade;
      String usermark;
      
      usermark = JOptionPane.showInputDialog("What is your mark");
      mark = Integer.parseInt(usermark);
      
      if(mark > 79)
      {
      Grade = "A";
      }
      else if(mark > 69)
      {
      Grade = "B";
      }
      else if(mark > 59)
      {
      Grade = "C";
      }
      else if(mark > 49)
      {
      Grade = "D";
      }
      else if(mark > 39)
      {
      Grade = "E";
      }
      else 
      {
      Grade = "F";
      }
      JOptionPane.showMessageDialog(null,"Your Grade is: \n" + Grade);
      System.exit(0);
   } 
}                      
                  
         