//package Unit5;

import java.util.Scanner;

public class Prctc23Multiplication {

    public static void main(String[] args) {
        
        Multiplication(0);
        System.out.println(" Have a Good Day");
    }
    
    public static void Multiplication(int num){

        Scanner input=new Scanner (System.in);
        System.out.print("Enter your Number : ");
        int number=Integer.parseInt(input.nextLine());
        System.out.println("Here's , Your's Multiplication Table  ");

        int i=1;
        while (i<=10){
            System.out.println(number +" * " + i + " = " + (number*i));
            i++;
        }

    }
}
