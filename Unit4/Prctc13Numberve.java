import java.util.Scanner;

public class Prctc13Numberve {

    public static void main(String[] args) {
        
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a Number : ");
        float num=Float.parseFloat(input.nextLine());

        if (num > 0) {
            System.out.println("Enter Numbered : " + num + " is Positive.");
        } else if (num < 0) {
            System.out.println("Enter Numbered : " + num + " is Negative.");
        } else {
            System.out.println("Enter Numbered : " + num + " is Zero.");
        }
    }
}