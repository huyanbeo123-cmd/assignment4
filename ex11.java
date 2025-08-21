import java.util.Scanner;
public class ex11 {
    public static void main(String[] args ){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input a,b,c for the quadratic equation: ");
        System.out.print("a = ");
        double a= Double.parseDouble(scanner.nextLine());
        System.out.print("b = ");
        double b= Double.parseDouble(scanner.nextLine());
        System.out.print("c = ");
        double c= Double.parseDouble(scanner.nextLine());
        if(a==0){
            System.out.println("This is a linear equation. ");
            System.out.println("The equation has one root: x = " +  (-b/c) );
        } else {
            double delta = b*b - 4*a*c;
            if(delta < 0 )
                System.out.println(" The equation has no real roots");
            else if (delta == 0)
                System.out.println("The equation has a double root x₁ = x₂ = " + ((-b/a)/2));
            else 
            {
                System.out.println("The equation has two distinct real roots");
                double x_1= ((-b + Math.sqrt(delta))/2 )/a;
                System.out.println("x₁ = " + x_1);
                double x_2= ((-b - Math.sqrt(delta))/2 )/a;
                System.out.println("x₁ = " + x_2);
            }
            
        }
    }
}
