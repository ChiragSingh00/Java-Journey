//import java.util.Scanner;

import java.util.Scanner;

public class Prctc22Factorial {

    public static void main(String[] args) {
        
        int result=factorial(0);
        System.out.println("Factorial : "+result);
    }

    public static int factorial(int num){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a Number : ");
        num=Integer.parseInt(input.nextLine());

        int fact=1;
        while (num >0){
            fact=fact*num;
            num--;

        }

        return fact;
    }
    
}
