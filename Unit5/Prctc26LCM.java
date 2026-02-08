import java.util.Scanner;

public class Prctc26LCM {

    public static void main(String[] args) {
        
        int lcm=lcm(0, 0);
        System.out.println("LCM : " + lcm);
        }

    public static int lcm(int num1, int num2){

        Scanner input=new Scanner(System.in);
        System.out.print("Enter First Number : ");
        num1=Integer.parseInt(input.nextLine());
        System.out.print("Enter Second Number : ");
        num2=Integer.parseInt(input.nextLine());

        int i=1;
        while(i<=num2){
            int fact=num1*i;
            if(fact%num2==0){
                return fact;
            }
        i++;
        }
        return 0;

    }
    
}
