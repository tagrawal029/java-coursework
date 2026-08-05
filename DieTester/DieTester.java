public class DieTester
{
   public static void main (String[] args)
   {
      Die die1 = new Die (); 
      die1.roll();
      Die die2 = new Die (); 
      die2.roll();
      int sum = die1.getSideUp() + die2.getSideUp(); 
      System.out.println(sum);
   }
}