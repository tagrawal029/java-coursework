public class RationalTest
{
   public static void main (String[] args)
   {
      Rational rat1 = new Rational(3, 9);
      Rational rat2 = new Rational(2, 3);
      System.out.println(rat1);
      rat1.negate();
      System.out.println(rat1);
      rat1.invert();
      System.out.println(rat1);
      System.out.println(rat1.toDouble());
      System.out.println(rat1.reduce());
      System.out.println(rat1.add(rat2));
   }
}



