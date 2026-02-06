import java.util.Scanner;

public class Prctc11CmpndIntrst {

    public static void main(String[] args) {
        
        Scanner input=new Scanner(System.in);
        System.out.print("Please Enter Principal Amount (Rs): ");
        long amnt=Long.parseLong(input.nextLine());
        System.out.print("Please Enter your Interest Rate : ");
        float rate=Float.parseFloat(input.nextLine());
        System.out.print("Please Enter your Time you borrowed for : ");
        float tme=Float.parseFloat(input.nextLine());

        double result=amnt*Math.pow((1+rate/100),tme);
        System.out.println("Compund Interest : " + result);
    }
    
}
