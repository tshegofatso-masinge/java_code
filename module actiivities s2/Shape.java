import javax.swing.JOptionPane;

public class Shape
{
   public String colour;
   public int size;
   public String type;
   
   public Shape()
   {
         }
   
   public Shape(String colour, int size, String type)
   {
      this.colour = colour;
      this.size = size;
      this.type = type;
   }
   
    public void displayInfo() 
    {
        System.out.println("Shape type: " + type);
        System.out.println("Colour: " + colour);
        System.out.println("Size: " + size);
   }
}