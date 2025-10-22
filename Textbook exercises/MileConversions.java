import javax.swing.JOptionPane;

public class MileConversions
{
   public static void main(String[] args)
   {
   int onemileininches = 1000;
   int onemileinfeet = 536;
   int onemileinyards = 56;
   int miles = Integer.parseInt(JOptionPane.showInputDialog("Please enter a value in miles"));
   
   System.out.println("The following are 4 miles in inches, feet and yards:");
   System.out.println("Inches:" + onemileininches * miles);
   System.out.println("Feet:" + onemileinfeet * miles);
   System.out.println("Yards:" + onemileinyards * miles);
   }
}