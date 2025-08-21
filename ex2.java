import java.util.Scanner;
public class ex2 {
    public static void  main(String[]args){
        Scanner scanner= new Scanner(System.in);
        System.out.println("How old are u? ");
        System.out.print("-Your answer: ");
        int age=Integer.parseInt(scanner.nextLine());
        if(age >= 60)
            System.out.println("Senior");
        else if ( age >= 20)
            System.out.println("Adult");
        else if ( age >=13)
            System.out.println("Teenager");
        else
            System.out.println("Child");
    }
}
