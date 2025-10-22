import javax.swing.JOptionPane;

public class _2024pastpaperOSA
{
   public static void main(String[] args)
   {
   String cntmeasure;
   
   cntmeasure = JOptionPane.showInputDialog(null,"Type measurement in centimeters");
   
   int centimeter = Integer.parseInt(cntmeasure);
   
   double conversion = centimeter * 0.397007874;
   
   JOptionPane.showMessageDialog(null,conversion);
   System.exit(0);
   }
}