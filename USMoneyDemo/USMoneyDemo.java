public class USMoneyDemo 
{
   public static void main (String[] args)
   {
      USMoney first = new USMoney (6, 120);
      USMoney second = new USMoney (7, 20);
      System.out.println(first.plus(second).getDol());
      System.out.println(first.plus(second).getCent());
   }
}