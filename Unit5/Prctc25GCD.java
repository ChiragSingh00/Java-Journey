import java.util.Scanner;

public class Prctc25GCD {
         
    public static void main(String[] args) {
        
        int ans=gcd(0, 0);
        System.out.println("GCD : " + ans);
    }

    public static int gcd(int num1,int num2){

        Scanner input=new Scanner(System.in);
        System.out.print("Enter First Number : ");
        num1=Integer.parseInt(input.nextLine());
        System.out.print("Enter Second Number : ");
        num2=Integer.parseInt(input.nextLine());

        int gcd=1;
        int i=2;
        int least=least(num1 ,num2);
        while (i<=least){
            if (num1 % i ==0 && num2 %i ==0){
                gcd=i;
            }
            i++;
        }
        return gcd;
   }


   public static int least(int num1,int num2){
    if(num1<num2){
        return num1;
    } else {
        return num2;
    }

   }
}

    

