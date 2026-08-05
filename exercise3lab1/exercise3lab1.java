import java.util.Scanner; 
public class exercise3lab1
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter weight on Earth: ");
        double earth = input.nextDouble();
        double mars = 0.37*earth;
        System.out.println("Weight on Mars: " + mars);



    }
}