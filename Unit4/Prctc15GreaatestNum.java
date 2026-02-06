import java.util.Scanner;

public class Prctc15GreaatestNum {
    public static void main(String[] args) {
         Scanner input=new Scanner(System.in);

         System.out.print("Enter First Number : ");
         int fnum=Integer.parseInt(input.nextLine());
         System.out.print("Enter Second Number : ");
         int snum=Integer.parseInt(input.nextLine());
         System.out.print("Enter Third Number : ");
         int tnum=Integer.parseInt(input.nextLine());

        if (fnum > snum && fnum > tnum) {
            System.out.println("First Number : " + fnum + " is greater.");
        } else if (snum > fnum && snum >tnum) {
            System.out.println("Second Number : " + snum + " is greater.");

        } else {
            System.out.println("Third Number : " + tnum + " is greater.");
        }

    }
}

