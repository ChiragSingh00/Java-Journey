public class Prctc29Fibonacci {

    public static void main(String[] args) {
        
        int num=80;
        int a=0 ,b=1;
        int i=1;
        //int sum=0;
        while(i<=num){
            System.out.print(a+" ");
            int sum=a+b;
            a=b;
            b=sum;
            i++;
        }
       
    }
    
}
