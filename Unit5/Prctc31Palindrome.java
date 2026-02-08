import java.util.Scanner;

public class Prctc31Palindrome {

    public static void main(String[] args) {
        
        if(isPalindrome(0)){
            System.out.println("Palindrome");
        }else{
            System.out.println("not palindrome.");
        }
    }

    public static boolean isPalindrome(int num){

        Scanner input=new Scanner(System.in);
        System.out.print("Enter a Number ; ");
        num=Integer.parseInt(input.nextLine());
        int origin=num;

        return origin==reverse(num);
    }

    public static int reverse(int num){
        int rev=0;
        //int i=0;
        while(num>0){
            int digit=num%10;
            rev=rev*10+digit;
            num/=10;
            //i++;

        }
    return rev;    

    }
    
}
