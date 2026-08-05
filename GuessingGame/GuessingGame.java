import java.util.Scanner; 
class GuessingGame {
  public static void main(String[] args) {
    int num = (int)(Math.random()*100+1);
    Scanner input = new Scanner(System.in);
    int count = 0; 
    int points = 0; 
	System.out.println("Enter a guess or 0 to exit: ");
    int guess = input.nextInt();
	while (guess!= 0){   
	    while (guess!=num) {
	    	if (guess == 0){
	    		break;
	    	}
	    	else if (guess>num){
	    		System.out.println("Too high");
	    		count++; 
	    	}
	    	else if (guess<num){
	    		System.out.println("Too low");
	    		count++; 
	    	}
	    	System.out.println("Try again! Enter a guess or 0 to exit: ");
	    	guess = input.nextInt(); 
	    	}
	    if (guess == 0){
	    	break;
	    }
	    System.out.println("Your answer is correct!"); 
	    System.out.println("You took " + count + " tries.");
	    if (count<=5){
	    	 points+=5;
	    	 System.out.println("You got 5 points for taking less than 6 guesses"); 
	    	 System.out.println("You have " + points + " points");
	    }
	    else if (count >=12){
	    	points-=5; 
	    	System.out.println("You lost 5 points for taking more than 11 guesses");
	    	System.out.println("You have " + points + " points");
	    }
	    else{
	    	System.out.println("You got 0 points for taking between 6-11 guesses");
	    	System.out.println("You have " + points + " points");
	    }
	    count = 0;
	    System.out.println("Thank you for playing. Would you like to play again? Your points will be saved.");
	    System.out.println("Enter 0 to exit, otherwise enter your new guess for the next game!");

	    guess = input.nextInt();
	    num = (int)(Math.random()*100+1);

	}
	System.out.println("Game has been exited.");
	}
}






//Guessing game: Create a java class called GuessingGame. 
    //Your program should  pick a random integer between 1 and 100.  
    //Then, it should ask the user to guess the number and should give feedback whether the number is greater than or less than the original number. 
    //You should create a loop, 
    //either ask the user for a number of times or until the user guessed the number correctly. The loop should end when the user guesses the number. 