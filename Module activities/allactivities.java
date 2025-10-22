import javax.swing.JOptionPane;

public class allactivities
{
   public static void main(String[] args)
   {
   double unitprice;
   int quantity;
   double totalprice;
   String quantityentered = JOptionPane.showInputDialog("Please enter the quantity");
   String priceentered = JOptionPane.showInputDialog("Please enter the price");
   
   quantity = Integer.parseInt(quantityentered);
   unitprice = Double.parseDouble(priceentered);
   
   totalprice = unitprice * quantity;
   JOptionPane.showMessageDialog(null, "Total price is : R" + totalprice);
   System.exit(0);
   }
}