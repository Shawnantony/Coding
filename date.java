import java.util.*;
class date
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the date");
        int date=sc.nextInt();
        System.out.println("Enter the month");
        int month=sc.nextInt();
        System.out.println("Enter the year");
        int year=sc.nextInt();
        int Datetotal=0;
        if(date < 32 && month < 13 && year >1500 && year < 9999)
        {
            Datetotal=date+month+year;
            System.out.println("Datetotal:"+ Datetotal);
        }
        else
        {
            System.out.println("Invalid date");
        }

    }
}