import java.util.Scanner;

public class Prctc24SumNums {

    public static void main(String[] args) {
        
        int ans=sum(0);
        System.out.println(" Answer" + ans);
    }

    public static int sum(int num){

        Scanner input=new Scanner(System.in);
        System.out.print("Enter an Integer : ");
        num=Integer.parseInt(input.nextLine());

     
        int add=0;
        while(num>0){
            add +=num%10;
            num /=10;
        }
        
        return add;
    }
}

