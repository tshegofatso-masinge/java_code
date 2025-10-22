import javax.swing.JOptionPane;

public class TestShape
{
   public static void main(String[] args)
   {
      Shape s1 = new Shape();
      
      s1.colour = "Blue";
      s1.size = 5;
      s1.type = "Square";
      
      Shape s2 = new Shape("Red", 67, "Triangle");
   }
}