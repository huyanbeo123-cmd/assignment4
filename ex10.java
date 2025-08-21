import java.util.Scanner;
public class ex10 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input x, y, z: ");
        System.out.print("x = ");
        double x = Double.parseDouble(scanner.nextLine());
        System.out.print("y = ");
        double y = Double.parseDouble(scanner.nextLine());
        System.out.print("z = ");
        double z = Double.parseDouble(scanner.nextLine());
        if ( ( x + y > z && x + z > y && z + y > z ) && x > 0 && y> 0 && z>0)
        {
            if (x == y && y == z )
                System.out.println("This is an equilateral triangle");
            else if(x == y || x == z || z==y)
                System.out.println("This is an isosceles triangle");
            else if ( x*x + y*y - z*z == 0 || x*x - y*y + z*z == 0 || -x*x + y*y + z*z == 0)
                System.out.println("This is a scalene triangle");
            else
                System.out.println("This is a normal triangle");
        }
        else 
            System.out.println("These sides cannot form a triangle");
        
    }
}
