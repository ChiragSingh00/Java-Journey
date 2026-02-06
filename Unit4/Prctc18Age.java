import java.util.Scanner;

public class Prctc18Age {

    public static void main(String[] args) {
        
        Scanner input=new Scanner(System.in);

        System.out.print("Enter your Age : ");
        int age=Integer.parseInt(input.nextLine());

        if (age < 13) {
            System.out.println("You are Child.");
        } else if (age < 20) {
            System.out.println("You're Teen.");
        } else if (age < 60) {
            System.out.println("You're Adult.");
        } else if (age > 60) {
            System.out.println("You're Senior.");
        }
    }
    
}
