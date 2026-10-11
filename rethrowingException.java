public class rethrowingException {
    static void checkNumber(int n){
        try{
        if(n < 0){
          throw new ArithmeticException("Number must be positive.");
        }
        System.out.println(n);
     }
     catch(ArithmeticException e){
        System.out.println("Exception caught in checkNumber()");
        throw e;
     }
    }
    public static void main(String[] args){
try{
    checkNumber(-10);
}
catch(ArithmeticException e){
    System.out.println(e.getMessage());
}
    }
}
