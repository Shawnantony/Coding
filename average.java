import java.util.*;
class average 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first number");
        double firstnumber=sc.nextDouble();
        System.out.println("Enter second number");
        double secondnumber=sc.nextDouble();
         System.out.println("Enter the third number");
        double thirdnumber=sc.nextDouble();
         System.out.println("Enter the fourth number");
        double fourthnumber=sc.nextDouble();
         System.out.println("Enter the fifth number");
        double fifthnumber=sc.nextDouble();
        double avg=((firstnumber+secondnumber+thirdnumber+fourthnumber+fifthnumber)/5);
        System.out.println("The average is " +  avg);
        
        
    }
}
