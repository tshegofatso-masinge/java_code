import javax.swing.JOptionPane;

public class if.statement
{
   public static void main(String[] args)
    {
      String answerstring;
      int answerInt;
      String name ="Tom";
   
      answerstring = JOptionPane.showInputDialog("What is 2 + 5");
      answerInt = Integer.parseInt(answerstring);
   
      if(answerInt == 7)
      {
         JOptionPane.showMessageDialog(null,"Congratulations\nCorrect answer");
         }
      else
      {
         JOptionPane.showMessageDialog(null,"Incorrect try again");
         }    
      System.exit(0);
   }
}