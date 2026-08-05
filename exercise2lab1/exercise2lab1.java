import java.util.Scanner; 
public class exercise2lab1
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number of gallons: ");
        double g = input.nextDouble();
        double l = g*3.78;
        System.out.println("Number of Liters: " + l);



    }
}