import java.util.Scanner;

public class Prctc4Add {

    public static void main(String[] args) {
        
    
    Scanner input=new Scanner(System.in);
    System.out.print("Enter Your salary");
    int salary=Integer.parseInt(input.nextLine());
    System.out.print("Your Hike Percentage");
    float hike=Float.parseFloat(input.nextLine());
    float hikes=salary*hike/100;
    float hikesu=salary+hikes;
    System.out.println("Original Salary : "+ salary + "\n Salary after hike : "+hikes + "\n Total Salary after Hike" + hikesu);
    }
}
