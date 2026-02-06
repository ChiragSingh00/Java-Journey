import java.util.Scanner;

public class Prctc16LeapYear {

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        
        System.out.print("Enter a Year");
        long yr=Long.parseLong(input.nextLine());

        if (yr % 4 == 0 && yr %100 != 0 || yr % 400 == 0){
            System.out.println("Entered Year : " + yr + " is a Leap Year");

        } else {
            System.out.println("Entered Year : " + yr + " is not a Leap Year.");
        }
    }
    
}
