import java.util.Scanner;

public class Prctc30Armstrong {

    public static void main(String[] args) {
       
        if(isArmstrong(0)){
            System.out.println(" is a Armstrong .");
        } else{
            System.out.println("is not a Armstrong.");
        }
    }

    public static boolean isArmstrong(int num){

        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number : ");
        num=Integer.parseInt(input.nextLine());
        int origin=num;

        int noofDigits=noofdigits(num);
        int ans=0;
        while(num>0){
            int lastdigit=num%10;
            num/=10;
            ans+=pow(lastdigit,noofDigits);
        }
    return ans==origin;    
    }
    
    public static int pow(int num1, int num2) {

        int result=1;
        int i=0;
        while(i<num2){
            result *=num1;
            i++;
        }
    return result;    
    }

    public static int noofdigits(int num){
        int digits=0;
        while(num>0){
            digits++;
            num/=10;
        }
    return digits;   
    }
}
