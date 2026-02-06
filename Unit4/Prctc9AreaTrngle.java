

import java.util.Scanner;

public class Prctc9AreaTrngle {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);

        System.out.print("Eenter Breadth of Triangle : ");
        float brdth=Float.parseFloat(input.nextLine());
        System.out.print("Eenter Height of Triangle : ");
        float hight=Float.parseFloat(input.nextLine());

        float result=0.5f*brdth*hight;

        System.out.println("Area of Triangle : " + result );

    }
    
}
