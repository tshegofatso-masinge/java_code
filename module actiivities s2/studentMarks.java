import javax.swing.JOptionPane;

public class studentMarks
{
   public static void main(String[] args)
   {
   String[] students = new String[10];
   
   students[0] = "Rick";
   students[1] = "Owens";
   students[2] = "Louis";
   students[3] = "Vuitton";
   students[4] = "Gucci";
   students[5] = "Valentino";
   students[6] = "Prada";
   students[7] = "Versacci";
   students[8] = "Rolex";
   students[9] = "Chrome heart";
   
   int[] marks = new int[10];
   
   marks[0] = 98;
   marks[1] = 89;
   marks[2] = 78;
   marks[3] = 56;
   marks[4] = 88;
   marks[5] = 76;
   marks[6] = 34;
   marks[7] = 67;
   marks[8] = 87;
   marks[9] = 99;
   
   System.out.println(students[1] + " " + marks[1]);
   
   }
} 