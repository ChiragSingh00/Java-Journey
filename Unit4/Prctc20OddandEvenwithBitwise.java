import java.util.Scanner;

public class Prctc20OddandEvenwithBitwise {

    public static void main(String[] args) {
        
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a Number : ");
        int a=Integer.parseInt(input.nextLine());
        

       if((a>>1)*2==a) {
            System.out.println("Entered Number : " + a + " is Even.");
       
        } else {
            System.out.println("Entered Number :" + a + " is Odd.");
       k }

        //Method 2

       if ((a&1)==1) {
             System.out.println("Entered Number :" + a + " is Odd.");
       }else{
             System.out.println("Entered Number : " + a + " is Even.");
       }
    }
    
}
