import java.util.Scanner;

public class Prctc28Reversenum {

    public static void main(String[] args) {
        
      
        int ans=reverse(0);
        System.out.println("Reversed Number : " + ans);
    }

    public static int reverse(int num){

        Scanner input=new Scanner(System.in);
        System.out.print("Enter a Number : ");
        num=Integer.parseInt(input.nextLine());

        //System.out.println("Original Number : " + num);
        
        int rev=0;
        while(num>0){
            int digit=num%10;
            rev=rev*10+digit;
            num/=10;
        }
        //i++;
        return rev;
    }
    
}
