import java.util.*;
class weight
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        double weight;
        System.out.println("Enter the body weight");
        double mass=sc.nextDouble();
        System.out.println("Enter the planet");
        String planet=sc.nextLine();
        if(planet=="Sun")
        {
            weight=mass*27.07;
        }
        else if(planet=="Mercury")
        {
            weight=mass*0.38;
        }
         else if(planet=="Venus")
        {
            weight=mass*0.91;
        } else if(planet=="Earth")
        {
            weight=mass*1;
        } else if(planet=="Mars")
        {
            weight=mass*0.38;
        } else if(planet=="Jupiter")
        {
            weight=mass*2.34;
        } else if(planet=="Saturn")
        {
            weight=mass*1.06;
        } else if(planet=="Uranus")
        {
            weight=mass*0.92;
        } else if(planet=="Neptune")
        {
            weight=mass*1.19;
        } else if(planet=="PLuto")
        {
            weight=mass*0.06;
        }
        else
        {
            System.out.println("Invalid");
        }

    }
}