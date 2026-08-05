import java.util.Scanner;

public class CalcTest
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a double: ");
        double num = input.nextDouble();
        System.out.println("Absolute value of double: ");
        System.out.println(Calculator01.abs(num));
        System.out.println("Square of double: ");
        System.out.println(Calculator01.square(num));
        System.out.println("Square root of double: ");
        System.out.println(Calculator01.sqRoot(num));
    }
}




