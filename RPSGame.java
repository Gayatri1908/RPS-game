import java.util.*;

public class RPSGame {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String choices[]={"Rock", "Paper", "Scissors"};
        int userScore=0, compScore=0;

        while (true){
            System.out.println("\n======choose an options======");
            System.out.println("1. Rock");
            System.out.println("2. Paper");
            System.out.println("3. Scissors");
            System.out.println("Enter 1-3: ");

            int user=sc.nextInt();
            if(user<1 || user>3){
                System.out.println("Invalid choice! Please enter 1, 2 or 3.");
                continue;
            }
            int userIndex= user-1;
            int compIndex=new Random().nextInt(3);
            System.out.println("\n You: " + choices[userIndex]+ "vs Computer: "+ choices[compIndex]);
            //case01- tie
            if (userIndex==compIndex){
                System.out.println("Its a Tie! ");
            }
            //case02-  user wins conditions logic
            else if (
                    (userIndex==0 && compIndex==2) ||(userIndex==1 && compIndex==0) || (userIndex==2 && compIndex==1)
            )
            {
                System.out.println("You Wins! ");
                userScore++;
            }
            //case03-  computer wins
            else {
                System.out.println("Computer Wins! ");
                compScore++;
            }
            //show scores
            System.out.println("Score - You: "+ userScore+ "| computer: "+ compScore);
            System.out.println("\nPlay Again? (y/n):  ");
            if (!
                    sc.next().toLowerCase().startsWith("y"))
                break;
        }
        System.out.println("\nFinal Score - You: "+ userScore+ "| Computer: " + compScore);
        System.out.println("Thanks for Playing Rock Paper Scissors Game! ");
    }
}
