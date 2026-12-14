public class ThirdProgram {

    int marks;
    String name;
    static String college = "CSVTU";

    // Constructor Overloading

    ThirdProgram() {
        marks = 0;
        name = "Rahul";
    }

    ThirdProgram(int marks) {
        this.marks = marks;
        name = "Jitendra";
    }

    ThirdProgram(int marks, String name) {
        this.marks = marks;
        this.name = name;
    }

    static void showCollege() {
        System.out.println("My College: " + college);
    }

    // Method Overloading

    void display() {
        System.out.println("Student marks: " + marks);
        System.out.println("Student name: " + name);
    }

    void display(String message) {
        System.out.println(message + " " + name);
    }

    public static void main(String[] args) {

        ThirdProgram s1 = new ThirdProgram();
        ThirdProgram s2 = new ThirdProgram(99);
        ThirdProgram s3 = new ThirdProgram(95, "S");

        s1.display();
        s2.display();
        s3.display();

        s3.display("Good Morning");

        ThirdProgram.showCollege();

        s1.display();

        System.out.println("\nNumbers from 1 to 5:");

        for (int j = 1; j <= 5; j++) {
            System.out.println(j + " ");
        }
    }
}