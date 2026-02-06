import java.util.Scanner;

public class Prctc12TemptoFrnt {

    public static void main(String[] args) {
         Scanner input=new Scanner(System.in);

         System.out.print("PLease Enter Temperature in Fahrenhit : ");
         float frhnt=Float.parseFloat(input.nextLine());
         float celsius=(frhnt-32)*5.0f/9.0f;
         System.out.println("Temperature in Celsius : " + celsius);
    }
}