import java.util.*;
class Calculator 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first number");
        int a=sc.nextInt();
        System.out.println("Enter second number");
        int b=sc.nextInt();
        System.out.println("Press a for addition");
        System.out.println("Press s for subtraction");
        System.out.println("Press m for multipilication");
        System.out.println("Press d for division");
        char ch=sc.next().charAt(0);
        if(ch=='a')
        {
            System.out.println(a+b);
        }
        else if(ch=='s')
        {
            System.out.println(a-b);
        }
        else if(ch=='m')
        {
            System.out.println(a*b);
        }
        else if(ch=='d')
        {
            System.out.println(a/b);
        }
        else
        {
            System.out.println("Invalid choice");
        }
        
    }
}


