import java.util.Scanner;
public class ex7 {
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Input x, y, z: ");
        System.out.print("x = ");
        double x = Double.parseDouble(scanner.nextLine());
        System.out.print("y = ");
        double y = Double.parseDouble(scanner.nextLine());
        System.out.print("z = ");
        double z = Double.parseDouble(scanner.nextLine());
        double largest = 0;
        if(x >= largest)
            largest = x;
        if(y>= largest)
            largest = y;
        if (z >= largest)
            largest = z;
        System.out.print("The largest number is " + largest);
            
        
                
    }
}
