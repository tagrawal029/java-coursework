import java.util.Scanner;

public class Calculator {
	public static double square(double x){
		double power = Math.pow(x, 2);
		return power; 
		}	
	public static double abs(double x){
		double ab = Math.abs(x);
		return ab;
		}	
	public static double sqRoot(double x){
		double root = Math.sqrt(x);	
		return root; 
	}
	
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a double: ");
        double num = input.nextDouble();
        System.out.println("Absolute value of double: ");
        System.out.println(Calculator.abs(num));
        System.out.println("Square of double: ");
        System.out.println(Calculator.square(num));
        System.out.println("Square root of double: ");
        System.out.println(Calculator.sqRoot(num));
    }
}