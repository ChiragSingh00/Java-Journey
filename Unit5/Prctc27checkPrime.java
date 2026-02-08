import java.util.Scanner;

public class Prctc27checkPrime {

    public static void main(String[] args) {
        
        boolean ans=isprime(0);
        if (ans){
            System.out.println("Prime");
        }else{
            System.out.println("not Prime");
        }
    }

    public static boolean isprime(int num) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a Number ; ");
        num=Integer.parseInt(input.nextLine());

        int i=2;
        while(i<num){
            if(num%i==0){
                return false;
            }
            i++;
        }

      return true; 
}
}
