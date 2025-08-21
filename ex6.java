import java.util.Scanner;
public class ex6 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input your score: ");
        double score=Double.parseDouble(scanner.nextLine());
        if(score > 10)
            System.out.print("Erorr");
        else if(score >=9)
            System.out.print("Excellent");
        else if ( score >= 8)
            System.out.print("Good");
        else if (score >=6.5)
            System.out.print("Fair");
        else if(score >=5)
            System.out.print("Average");
        else if(score >=0)
            System.out.print("Fail");
        else 
            System.out.print("Erorr");
    }
}
