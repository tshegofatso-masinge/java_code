import javax.swing.JOptionPane;

public class activity21
{
   public static void main(String[] args)
   {
   int [] marks = new int[10];
   
   marks[0] = Integer.parseInt(JOptionPane.showInputDialog("Please enter a mark"));
   marks[1] = Integer.parseInt(JOptionPane.showInputDialog("Please enter a mark"));
   marks[2] = Integer.parseInt(JOptionPane.showInputDialog("Please enter a mark"));
   marks[3] = Integer.parseInt(JOptionPane.showInputDialog("Please enter a mark"));
   marks[4] = Integer.parseInt(JOptionPane.showInputDialog("Please enter a mark"));
   marks[5] = Integer.parseInt(JOptionPane.showInputDialog("Please enter a merk"));
   marks[6] = Integer.parseInt(JOptionPane.showInputDialog("Please enter a mark"));
   marks[7] = Integer.parseInt(JOptionPane.showInputDialog("Please enter a mark"));
   marks[8] = Integer.parseInt(JOptionPane.showInputDialog("Please enter a mark"));
   marks[9] = Integer.parseInt(JOptionPane.showInputDialog("Please enter a mark"));
   
   System.out.println(marks[0]);
   System.out.println(marks[1]);
   System.out.println(marks[2]);
   System.out.println(marks[3]);
   System.out.println(marks[4]);
   
   }
}