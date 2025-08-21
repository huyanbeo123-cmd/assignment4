import java.util.Scanner;
public class ex8 {
    public static void main(String[] args )
    {
        Scanner scanner= new Scanner (System.in);
        System.out.println("Input (x,y): ");
        System.out.print("x = ");
        double x = Double.parseDouble(scanner.nextLine());
        System.out.print("y = ");
        double y = Double.parseDouble(scanner.nextLine());
        System.out.println("Check the quadrant of (x,y): ");
        if( x > 0 && y > 0)
            System.out.println("The point is in the 1st quadrant");
        else if ( x < 0 && y > 0)
            System.out.println("The point is in the 2nd quadrant");
        else if (x < 0 && y < 0)
            System.out.println("The point is in the 3rd quadrant");
        else if (x > 0 && y < 0)
            System.out.println("The point is in the 4th quadrant");
        else 
            System.out.println("The point is on an axis");
    }
    
}
