import java.util.Scanner;
public class office
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter age: ");
        int age = input.nextInt(); 
        System.out.println("Enter years of citizenship: ");
        int citizen = input.nextInt(); 
        if (age>29 && citizen>8){
            System.out.println("You are eligible for the senate and house.");
        }
        else if (age>24 && citizen>6){
            System.out.println("You are eligible for the house, but not the senate.");
        }
        else{
            System.out.println("You are not eligible for the senate or house.");
        }
    }
}