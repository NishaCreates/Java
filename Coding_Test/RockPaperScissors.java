public class RockPaperScissors {
    public static void main(String[] args) {
        
        String[] choices={"Rock","Paper","Scissors"};

        int userChoice = 0;
        System.out.println("User's Choice :" + choices[userChoice]);

        int computerChoice = (int)(Math.random() * 3);
        System.out.println("Computer's Choice is :" + choices[computerChoice]);

        if(userChoice==computerChoice){
          System.out.println("It's a tie");
        }
        else if((userChoice==0 && computerChoice==2)||
               (userChoice==1 && computerChoice==0)||
               (userChoice==2 && computerChoice==1))
        {
            System.out.println("User Wins");
        }
        else{
            System.out.println("Computer Wins");
        }
    }
}
