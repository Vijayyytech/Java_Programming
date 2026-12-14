public class FifthProgram {
    public static void main(String[] args) {

        String str = "Hello Java";
        System.out.println("Original String:" + str);
        System.out.println("length:" + str.length());
        System.out.println("Char at 1:" + str.charAt(1));

        System.out.println("Upper case:" + str.toUpperCase());
        System.out.println("Lower case:" + str.toLowerCase());
        System.out.println("Substr:" + str.substring(6));
        System.out.println("Java index:" + str.indexOf("Java"));

        System.out.println("Contains Hello:" + str.contains("H"));
        System.out.println("Replace:" + str.replace("Java", "World"));
        System.out.println("Equal:" + str.equals("JAVA"));

        StringBuilder sb = new StringBuilder("Hello");
        System.out.println("StringBuilder functions:");

        sb.append("Java");
        System.out.println("After append:" + sb);

        sb.insert(5, "World");
        System.out.println("After insert:" + sb);

        sb.replace(6, 11, "Student");
        System.out.println("After replace:" + sb);

        sb.delete(5, 13);
        System.out.println("After deleting:" + sb);

        sb.reverse();
        System.out.println("After reversing:" + sb);

        StringBuffer bs = new StringBuffer("Hello");
        System.out.println("StringBuffer:");

        bs.append("Java");
        System.out.println("After append:" + bs);

        bs.insert(5, "Student");
        System.out.println("After insert:" + bs);

        bs.replace(6, 11, "CSVTU");
        System.out.println("After replace:" + bs);

        bs.delete(5, 13);
        System.out.println("After delete:" + bs);

        bs.reverse();
        System.out.println("After reverse:" + bs);
    }
}