//package Unit5;

public class PatternwithWhikeLoop {

    public static void main(String[] args) {
        System.out.println("If done ,very good.");
        patterns();
        poattern2();
    }
  
    public static void patterns(){

        int i = 0;
        while(i<5){
            System.out.print("         *");
            int j=0;
            while(j<i){
                System.out.print("  *");
                j++;
            }
            System.out.println();
            i++;
        } 
    } 

       
        public static void poattern2(){
        int a = 5;
        while(a>=1){
           
            int b=1;
            while(b<=a){
                System.out.print(" * ");
                b++;
            }
            System.out.println();
            a--;
        
        }
      

    }
    
}
