import java.util.Random;
import java.util.Scanner;


public class guess_the_number {

    public static void main(String[] args) {
           Scanner sc = new Scanner(System.in);
           System.out.print("enter number:- ");
            int userinput = sc.nextInt();
        

         Random rd = new Random();
         int computerinput = rd.nextInt(    100);
        //  System.out.println(computerinput);
        
        while (userinput!=computerinput) {
            if(userinput>computerinput){
                System.out.println("guess the smaller");
            }
            if(userinput<computerinput){
                System.out.println("guess the lager");
            }
            System.out.println("enter again: ");
            userinput = sc.nextInt();
        }
        System.out.println("Win");
    }
    
}
