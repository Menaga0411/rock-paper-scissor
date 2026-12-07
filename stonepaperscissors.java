import java.util.Scanner;
import java.util.Random;
 public class stonepaperscissors{
    public static void main(String[] args){
        int play;
        System.out.println("Welcome to stone paper sciccors Game!");
        Scanner scan=new Scanner(System.in);
               do{
               
        System.out.println("1.stone");
        System.out.println("2.paper");
        System.out.println("3.sciccors");
        System.out.println("enter your choice:");
        int userchoice=scan.nextInt();System.out.println("your choice is"+userchoice);

        Random rand=new Random();
        int Aichoice=rand.nextInt(3)+1;
        System.out.println("Ai selected"+Aichoice);
        String[] choices={"","stone","paper","sciccors"};
        System.out.println("your choice:"+choices[userchoice]);
        System.out.println("Aichoice:"+choices[Aichoice]);
        if(userchoice==Aichoice){
            System.out.println("match draw");
        }
        else if((userchoice==1 && Aichoice==3)||
               (userchoice==2 && Aichoice==1)||
               (userchoice==3 && Aichoice==2)){
                System.out.println("congratulations you win!");
               }
               else{
                System.out.println("Ai wins");
               }System.out.println("play again?1.yes 0.no");
                play=scan.nextInt();
               } while(play ==1);
               System.out.println("Thanks for playing!");
            
               scan.close();




    }

}