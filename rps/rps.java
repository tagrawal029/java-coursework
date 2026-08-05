import java.util.Scanner;
public class rps
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Choose rock, paper, or scissor: ");
        String user = input.nextLine(); 
        int num = (int)(Math.random()*3);
        String comp;
        if (num==0){
            comp = "rock";

        }
        else if(num==1){
            comp = "paper";
        }
        else{
            comp = "scissor"; 
        }
        System.out.println("Computer did " + comp);
        if (comp.equals(user)){
            System.out.println("Tie.");
        }
        else if (comp.equals("rock") && user.equals("scissor")){
            System.out.println("Computer wins");
        }
        else if (comp.equals("scissor") && user.equals("rock")){
            System.out.println("User wins");
        }
        else if (comp.equals("scissor") && user.equals("paper")){
            System.out.println("Computer wins");
        }
        else if (user.equals("scissor") && comp.equals("paper")){
            System.out.println("User wins");
        }
        else if (comp.equals("rock") && user.equals("paper")){
            System.out.println("User wins");
        }
        else if (comp.equals("paper") && user.equals("rock")){
            System.out.println("Computer wins");
        }
        else{
            System.out.println("User error: Did not choose (rock, paper, or scissor)");
        }

    }
}
