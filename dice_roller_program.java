import java.util.Random;
import java.util.Scanner;

public class dice_roller_program{
    public static void main(String args[]){
        //JAVA dice Roller Program
        //declare variables
        //get no. of dice from the user
        //check if no.of dice>0
        //get the total
        //display ascii of dice

        Scanner scanner =new Scanner(System.in);
        Random random=new Random();
        int nuOfDice;
        int total=0;
        System.out.print("Enter the no.of dice to roll : ");
        nuOfDice=scanner.nextInt();
        if(nuOfDice>0){
            for(int i=0;i<nuOfDice;i++){
                int roll=random.nextInt(1,7);
                System.out.println("you rolled "+roll);
                printdice(roll);
                total+=roll;
            }
            System.out.print("Total : "+total);

        }
        else{
            System.out.println("No. of dice must be greater than 0");
        }

        scanner.close();

    }
    static void printdice(int roll){
        String dice1= """
                -------
               |       |
               |   ●   |
               |       |
                -------
                """;
        String dice2= """
                -------
               | ●     |
               |       |
               |     ● |
                -------
                """;
        String dice3= """
                -------
               | ●     |
               |   ●   |
               |     ● |
                -------
                """;
        String dice4= """
                -------
               | ●   ● |
               |       |
               | ●   ● |
                -------
                """;
        String dice5= """
                -------
               | ●   ● |
               |   ●   |
               | ●   ● |
                -------
                """;
        String dice6= """
                -------
               | ●   ● |
               | ●   ● |
               | ●   ● |
                -------
                """;
        switch(roll){
            case 1-> System.out.println(dice1);
            case 2-> System.out.println(dice2);
            case 3-> System.out.println(dice3);
            case 4-> System.out.println(dice4);
            case 5->System.out.println(dice5);
            case 6->System.out.println(dice6);
            default -> System.out.println("Invalid Roll");

        }
    }
}
 