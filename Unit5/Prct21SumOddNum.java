//package Unit5;

import java.util.Scanner;

public class Prct21SumOddNum {

    public static void main(String[] args) {
        
        int result=OddSum(0);
        System.out.println("Your Sum : " + result);
    }

    public static int OddSum(int num){
        Scanner input=new Scanner(System.in);
        System.out.print("Entr numbers");
         num=Integer.parseInt(input.nextLine());

        int i=1;
        int add=0;
        while (i<=num){

            add=+i;
            i+=2;
            
        }
        
        return add;
    }
    
}
