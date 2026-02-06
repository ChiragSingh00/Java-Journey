import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner input=new Scanner (System.in);
        System.out.print("Please Enter your Name : ");
        String name=input.nextLine();
        System.out.print("Please Enter your Age : ");
        int age=Integer.parseInt(input.nextLine());
        System.out.print("Enter your Jouney Details (e.g. Mumbai to Delhi) :");
        String jouney=input.nextLine();
        System.out.println("Welcome to Journey Mr." + name + " \n aged with"+age + " \n Here's your Details:\n"+jouney);


    }
}
