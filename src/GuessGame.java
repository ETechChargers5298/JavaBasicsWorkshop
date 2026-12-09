import java.util.Scanner;

public class GuessGame {

    public static void main(String[] args) {

        // Create a Scanner object to be able to ask for information in the console
        Scanner scan = new Scanner(System.in);

        // Create a random number from 1 to 10
        int randomNum = (int)(Math.random()*10+1);

        // Prompt the user to type something into the console
        String userPrompt = "Guess a number from 1 to 10: ";

        System.out.println(userPrompt);
        // Create a loop to repeat guesses until they get it correct
        while(true){
            
            // Record the value from the User as lowercase letters and store as a String
            String userInput = scan.nextLine();
            
            // Convert the String letters to an int
            if(userInput.indexOf('.') != -1){
               System.out.println("Decimals are not allowed, try again."); 
                continue;
            } 
            int userInt = Integer.parseInt(userInput);

            // Compare the users guess int with the random int:
            System.out.println("You guessed: " + userInput);
                
                // If the number is correct, tell them congratulations!
            if(userInt == randomNum){
                System.out.println("Correct! Let's go again.");
                randomNum = (int)(Math.random()*10+1);
                System.out.println(userPrompt);
                
            } else if(userInt < randomNum){
                System.out.println("The number is higher.");
            } else if(userInt > randomNum){
                System.out.println("The number is lower.");
            } // If the number is wrong, tell them ???
            

        }

    } //close the main method
    
} //close the class