import javax.swing.JOptionPane;

public class revq4pg72
{
   public static void main(String[] args)
   {
   String numberguess;
   int secretnumber = 99;
   int a = 0;
   
   while( a != 99 )
   {
      numberguess = JOptionPane.showInputDialog(null, "Guess the secret number");
      a = Integer.parseInt(numberguess);
      
      if( a > secretnumber)
      {
      JOptionPane.showMessageDialog(null,"number is too big");
      }
      else if ( a < secretnumber)
      {
      JOptionPane.showMessageDialog(null,"number is too little");
      }
      else if ( a == secretnumber)
      {
      JOptionPane.showMessageDialog(null,"CORRECT!!");
      }
    }
    System.exit(0);
  }
}
