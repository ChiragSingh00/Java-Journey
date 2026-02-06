import java.util.Scanner;

public class Prctc3Input {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter your Company: ");
        String company=input.nextLine();
        System.out.println("Your's "+ company + "is eligible for Funding");
    }
}
