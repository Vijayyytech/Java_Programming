public class FourthProgram {

    public static int fact(int n) {

        if (n == 0)
            return 1;

        return n * fact(n - 1);
    }

    // Constructor
    protected void finalize() {
        System.out.println("Unwanted collection pattern");
    }

    public static void main(String[] args) {

        int n = 5;

        int result = fact(n);

        System.out.println(result);

        FourthProgram fp = new FourthProgram();
        FourthProgram fp1 = new FourthProgram();

        fp = null;
        fp1 = null;

        System.gc();

        System.out.println("Program finished");

        String str = "Hello";

        System.out.println(str);

        str.concat("World");

        System.out.println("After concat " + str);

        str = str.concat("World");

        System.out.println("After concat " + str);
    }
}