import java.util.Scanner;
import java.util.Random;
public class rock_paper_scissors {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        Random random=new Random();
        String[] choices={"rock","paper","scissors"};
        String playerChoice;
        String computerChoice;
        String playAgain="yes";
        do{
        System.out.print("Enter your Move (rock , paper , scissors) : ");
        playerChoice=scanner.nextLine().toLowerCase();
        if(!playerChoice.equals("rock") &&
           !playerChoice.equals("paper")&&
           !playerChoice.equals("scissors")){
            System.out.println("Invalid Choice");
            continue;
           }
           computerChoice=choices[random.nextInt(3)];
           System.out.println("Computer Choice : "+ computerChoice);
           if(computerChoice.equals(playerChoice)){
            System.out.println("Its's tie!");

           }
           else if((playerChoice.equals("rock")&&computerChoice.equals("scissors"))||
                    (playerChoice.equals("scissors")&&computerChoice.equals("paper"))||
                    (playerChoice.equals("paper")&&computerChoice.equals("rock"))){
            System.out.println("You win!");

           }
           else{
            System.out.println("You lose!");

           }
           System.out.print("Play Again (yes/no) : ");
           playAgain=scanner.nextLine().toLowerCase();

        }
        while(playAgain.equals("yes"));
        System.out.println("Thanks for Playing!");
        
        scanner.close();
    }
    
}
