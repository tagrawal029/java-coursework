public class SwapperDemo 
{
   public static void main (String[] args)
   {
      Swapper swap = new Swapper(7, 12);
      System.out.println("x: " + swap.getX());
      System.out.println("y: " + swap.getY());
      swap.swap(); 
      System.out.println("x: " + swap.getX());
      System.out.println("y: " + swap.getY());
   }
}