import java.util.Scanner;

public class ifelse {
    public static void main(String args [])
    {
        System.out.print("enter your age:-");
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        if (age < 18)
        {
            System.out.println("you are not adult");
            System.out.println("wait for some time");
        }
        else
        {
            System.out.println("you are adult");
            System.out.println("you can vote");

        }
        System.out.println("thank you for using this program");
    }
    
}
