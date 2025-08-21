import java.util.Scanner;
public class ex5 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("Choose a day from 2 to 8: ");
        int day=Integer.parseInt(scanner.nextLine());
        switch(day)
        {
            case 2:
                System.out.print("Monday");
                break;
            case 3:
                System.out.print("Tuesday");
                break;
            case 4:
                System.out.print("Wednesday");
                break;
            case 5:
                System.out.print("Thursday");
                break;
            case 6:
                System.out.print("Friday");
                break;
            case 7:
                System.out.print("Saturday");
                break;
            case 8:
                System.out.print("Sunday");
                break;
            default:
                System.out.print("Error");
                break;
        
        }
        
    }
    
}
