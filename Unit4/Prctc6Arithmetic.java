import java.util.Scanner;

public class Prctc6Arithmetic {

    public static void main(String[] args) {
     
        Scanner input=new Scanner(System.in);
        System.out.print("Enter First Number : ");
        float a=Float.parseFloat(input.nextLine());
        System.out.print("Enter Second Number : ");
        float b=Float.parseFloat(input.nextLine());

        System.out.println("Results of All Arithmetic Operators");
        System.out.println("Addition :" + (a+b) + "\nSubtraction :" + (a-b) + "\nMultiplication :" + (a*b) + "\nDivision :" + (a/b) + "\nModulus :" + (a%b));
    }
    
}
