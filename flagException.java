import java.util.Scanner;
public class flagException{
    static boolean flag = true;
    static int H;
    static int B;
    
    static{
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter H: ");
        H = sc.nextInt();
         System.out.println("Enter B: ");
        B = sc.nextInt();
    if(H <= 0 || B <= 0){
    flag = false;
    System.out.println("System.lang.java: Height Base must be positive.");
    }
}
    public static void main(String[] args){
        
        if(flag){
            System.out.println("Area = "+ B*H);
        }
    }
}