import java.util.Scanner;

public class Prctc17Grades {

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);

        System.out.print("Enter your Grade : ");
        float grd=Float.parseFloat(input.nextLine());

        if (grd > 90) {
            System.out.println("Your's Grade is A.");
        } else if (grd > 75){
            System.out.println("Your's Grade is B.");
        } else if (grd > 60) {
            System.out.println("Your's Grade is C.");
        } else if (grd > 30){
            System.out.println("Your's Grade is D.");
        } else if (grd < 30){
            System.out.println("Your's Grade is F.");
        }
    }
    
}
