import java.util.Scanner; 
public class project1lab1
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter dollar amount(as double): ");
        double dollarAmount = input.nextDouble();
        int quarterNumber = (int)((dollarAmount)/0.25);
        double remainingAmount = dollarAmount % 0.25;
        int dimeNumber = (int)((remainingAmount)/0.1 + 0.05);
        remainingAmount %= 0.1;
        int nickelNumber = (int)((remainingAmount)/0.05 +0.025);
        remainingAmount %= 0.05;
        int pennyNumber = (int)((remainingAmount)/0.01 + 0.005);
        remainingAmount %= 0.01;
        System.out.println("Dollar amount has: " + quarterNumber + " quarters, " + dimeNumber + " dimes, " + nickelNumber + " nickels, and " + pennyNumber + " pennies!");
    }
}



