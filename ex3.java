import java.util.Scanner;
public class ex3 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("CHECKING A LEAP YEAR: ");
        int year=Integer.parseInt(scanner.nextLine());
        if( (year%4 == 0 && year % 100!=0) || year %400==0 )
            System.out.println(year + " is a leap year");
        else
            System.out.println(year + " is not a leap year");
    }
}
