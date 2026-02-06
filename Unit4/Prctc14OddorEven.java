import java.util.Scanner;

public class Prctc14OddorEven {

    public static void main(String[] args) {
        
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a Number : ");
        int num=Integer.parseInt(input.nextLine());

        if (num % 2 ==0) {
            System.out.println("Entered Number : " + num + " is Even.");

        } else {
            System.out.println("Entered Number : " + num + " is Odd.");
        }
    }
    
}
