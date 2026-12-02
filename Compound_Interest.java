import java.util.*;
class Compound_Interest 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter principle,rate,time");
        double p=sc.nextInt();
        double r=sc.nextInt();
        double t=sc.nextInt();
        double CI=(p*Math.pow((1.0+(r/100.0)),t)-p);
        System.out.println("The answer is " + CI );

    }
    
}
