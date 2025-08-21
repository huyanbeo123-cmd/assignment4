import java.util.Scanner;
public class ex4 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Input your x and y");
        System.out.print("x = ");double x=Double.parseDouble(scanner.nextLine());
        System.out.print("y= ");double y=Double.parseDouble(scanner.nextLine());
        System.out.println("CHOOSE 1 OF 4 CALCULATION(+,-,*,/)");
        String op = scanner.nextLine();
        switch(op){
            case "+":
                System.out.print( "x + y =");
                System.out.println( x + y);
                break;
            case "-":
                System.out.print( "x - y =");
                System.out.println( x - y);
                break;
            case "*":
                System.out.print( "x * y =");
                System.out.println( x * y);
                break;
            case "/":
                System.out.print( "x / y =");
                System.out.println( x / y);
                break;
                
                
        }
      
            
        
    }
}
