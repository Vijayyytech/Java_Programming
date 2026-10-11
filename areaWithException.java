class NegativeInputException extends Exception{
    NegativeInputException(String msg){
        super(msg);
    }
}
 class areaWithException{
    public static void area(int B, int H) throws NegativeInputException{
        if(B<0 || H<0){
            throw new NegativeInputException("Negative value can not be accepted here.");
        }
        else{
            System.out.println("Area = "+ B*H);
        }
    }
    public static void main(String[] args){
        int b = -10;
        int h = 10;
        try{
            area(b,h);
        }
        catch(NegativeInputException e){
            System.out.println(e.getMessage());
            System.out.println(e);
        }
    }
}