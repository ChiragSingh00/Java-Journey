import java.util.Scanner;

public class Prctc7FloatPrdct {

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        
        System.out.print("Enter First Floating Number : ");
        float a=Float.parseFloat(input.nextLine());
        System.out.print("Enter SecondFloating Number : ");
        float b=Float.parseFloat(input.nextLine());

        System.out.println("Floating Multiplication : " + (a*b));

    }
    
}
