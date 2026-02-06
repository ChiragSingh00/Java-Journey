import java.util.Scanner;

public class Prctc8Perimeter {
    public static void main(String[] args) {
        
    Scanner input=new Scanner(System.in);
    System.out.print("Enter Side A");
    float a=Float.parseFloat(input.nextLine());
    System.out.print("Enter Side B");
    float b=Float.parseFloat(input.nextLine());
    System.out.print("Enter Side C");
    float c=Float.parseFloat(input.nextLine());
    System.out.print("Enter Side D");
    float d=Float.parseFloat(input.nextLine());

    float result=a+b+c+d;
    System.out.println("Perimeter of Rectangle ABCD : " + result);
    }
}
