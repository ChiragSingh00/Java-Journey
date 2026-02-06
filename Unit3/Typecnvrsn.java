

public class Typecnvrsn {
     public static void main(String[] args) {
        
     
    //Implicit
    long mylng=57;
    float myflt=3;
    double mydbl=3f;
    
    //Explicit
    float myflot=(float)4.8d;
    long mylong=(long)5.8;
    int myint=(int)4.67;

    System.out.println("Implicit\n"+ mylng + "\n" +myflt + "\n" + mydbl);
    System.out.println("Explicit\n" + myflot + "\n" + mylong + "\n" +myint);
     }
}
