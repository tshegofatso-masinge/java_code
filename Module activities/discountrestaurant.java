import javax.swing.JOptionPane;

public class discountrestaurant
{   
   public static void main(String[] args)
   { 
   String age;
   int agenumber;
   String Totalpayment;
   int paymentnumber;
   
   age = JOptionPane.showInputDialog("What is your age");
   Totalpayment = JOptionPane.showInputDialog("Total Payment");
   
   agenumber = Integer.parseInt(age);
   paymentnumber = Integer.parseInt(Totalpayment);
   
   int amountdiscount = paymentnumber * 25/100;
   int amountincdiscount = paymentnumber * 75/100;
   
   if((agenumber < 12)||(agenumber > 60))
   { 
   JOptionPane.showMessageDialog(null, "Amount:" + paymentnumber + "\nDicsount:-" + amountdiscount + "\nFinal amount:" + amountincdiscount);
   }
   else 
   {
   JOptionPane.showMessageDialog(null,"No discount");
   }
   System.exit(0);
   }
}
   