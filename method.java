import java.util.*;
public class method {
    public static int calculatesum(int a,int b)
    {
        int sum=a+b;
        return sum;
    }
    public static int squareroot (int a)
    {
        int c=(a*a);
        return c;
    }
    public static int qube(int b) 
    {
        int qube = b*b*b;
        return qube;
    }


    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter first number :- ");

        int a = sc.nextInt();
        System.out.print("enetr second number :- ");
        int b = sc.nextInt();
        
        int sum = calculatesum(a, b);
        int c =squareroot(a);
        int qube = qube(b);


        System.out.println("sum of two number is:- "+sum);
        System.out.println("the root of a is:- "+c);
        System.out.println("the qube of b is :- "+qube);


            
    }
    
}
