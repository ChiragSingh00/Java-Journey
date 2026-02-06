import java.util.Scanner;

public class Prctc19BitwiseOprtrs {

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);   
        
        System.out.print("Enter First Number : ");
        int a=Integer.parseInt(input.nextLine());
        System.out.print("Enter Second Number");
        int b=Integer.parseInt(input.nextLine());

        System.out.println("Bitwise Operators");
        System.out.println("AND oprtr " + (a&b));
        System.out.println("OR oprtr" + (a|b));
        System.out.println("XOR oprtr" + (a^b));
        System.out.println("Compliment oprtr" + (~a));
        System.out.println("Left Shift oprtr" + (a<<2));
        System.out.println("Right Shift oprtr" + (a>>2));
    }
    
}
