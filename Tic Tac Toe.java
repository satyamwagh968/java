
import java.util.*;

public class tictactoe {
        static String[] x;
        static String turn;
        
    static String checkWinner(){
        for(int a=0;a<8;a++){
            String line = null;


            switch (a) {
                case 0:
                    line = x[0] + x[1] + x[2] ;                  
                    break;
                case 1:
                    line = x[3] + x[4] + x[5] ;
                    break;
                case 2:
                    line = x[6] + x[7] + x[8] ;
                    break;
                case 3:
                    line = x[0] + x[4] + x[8] ;
                    break;
                case 4:
                    line = x[2] + x[4] + x[6] ;
                    break;
                case 5:
                    line = x[0] + x[3] + x[6] ;
                    break;
                case 6:
                    line = x[1] + x[4] + x[7] ;
                    break; 
                case 7:
                    line = x[2] + x[5] + x[8] ;
                    break; 
            }
            if(line.equals("XXX")){
                return "X";
            }
            else if(line.equals("OOO")){
                return "O";
            }
        }

        for(int a=0; a<9; a++){
            if(Arrays.asList(x).contains(String.valueOf(a + 1))){
                break;
            }
            else if(a == 8){
                return "Drown";
            }
        }
        System.out.println(turn + "turn's; enter the slot number to place"+turn+"in:");
        return null;
    }
    static void printx(){
        System.out.println("|---|---|---|");
        System.out.println("| "+x[0]+" | "+x[1]+" | "+x[2]+" | ");
        System.out.println("|---|---|---|");
        System.out.println("| "+x[3]+" | "+x[4]+" | "+x[5]+" | ");
        System.out.println("|---|---|---|");
        System.out.println("| "+x[6]+" | "+x[7]+" | "+x[8]+" | ");
        System.out.println("|---|---|---|");

    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        x = new String[9];
        turn = "X";
        String winner = null;
          

    
        for(int a=0;a<9;a++){
            x[a] = String.valueOf(a + 1);
        }
        System.out.println("wellcome ");
        printx();
        System.out.println("X will play first: enter the slot");

        while (winner == null) {
            int numInput;

            try{
                 numInput=in.nextInt();
                 if(!(numInput>0 && numInput<9)){
                    System.out.println("envalid input, try again");
                    continue;
                 }
                 if(x[numInput - 1].equals(String.valueOf(numInput))){
                    x[numInput - 1] = turn;

                    turn = turn.equals("X")?"O":"X";
                    printx();
                    winner = checkWinner();

                 }
                 else{
                    System.out.println("Slot already taken;re-enter slot number"); 
                }

            }
            catch(InputMismatchException e){
                System.out.println("envalid input: re-enter slot number:");
                in.nextLine();
            }
            
        }
        if(winner.equalsIgnoreCase("drown")){
            System.out.println("It's drown; thanks to play the game");

        }
        else{
            System.out.println("Congratulations"+ winner +"'s won| thanks to playing");
        }
        in.close();
    }
}
