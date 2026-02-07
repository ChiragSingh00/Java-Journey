import java.util.Scanner;
 /**
  * This is Java Docs
  */
public class Prctc5Swap {
    /**
     * Intro to Java Docs
     * @param args
     */
    public static void main(String[] args) {
        
    int a =2;
    int b=4;
    System.out.println("Before Swapping : "+ a + " " + b );
    int temp=a;
    a=b;
    b=temp;
    System.out.println("After Swapping : "+ a + " " + b );

    //With user input
    Scanner input=new Scanner(System.in);
    System.out.print("Enter First Number to Swap");    
    int c=Integer.parseInt(input.nextLine());
    System.out.print("Enter Second Number to Swap"); 
    int d=Integer.parseInt(input.nextLine());
    System.out.println("Before Swapping with user Input : " + c + " " + d);
    int tempo=c;
    c=d;
    d=tempo;
    System.out.println("After Swapping With user Input : " + c + " " + d) ;
 
} 
}
