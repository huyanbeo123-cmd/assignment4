import java.util.Scanner;
public class ex1 {
    public static void main(String[]args){
        Scanner scanner= new Scanner(System.in);
        System.out.print("Choose a number: ");
        int x=Integer.parseInt(scanner.nextLine());
        if(x%2==1)
            System.out.println(x + " is odd number");
        else
            System.out.println(x + " is even number");
        
        
        
    }
}
