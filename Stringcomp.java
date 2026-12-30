import java.util.*;
class Stringcomp
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first word");
        String str1=sc.nextLine();
        System.out.println("Enter the second word");
        String str2=sc.nextLine();
        if(str1.equals(str2))
        {
        System.out.println("str1 and str2 are same");
        }
        else
        {
            System.out.println("str1 and str2 are not same");
        }
    }
}