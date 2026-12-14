import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    int marks;

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Marks: " + marks);

        if (marks >= 40) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        if (marks >= 90) {
            System.out.println("Grade: A+");
        } else if (marks >= 40) {
            System.out.println("Grade: C");
        }
    }
}

public class OOPFundamentals {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Student s1 = new Student();

        System.out.println("Enter the student name:");
        s1.name = sc.nextLine();

        System.out.println("Enter roll number:");
        s1.rollNo = sc.nextInt();

        System.out.println("Enter marks:");
        s1.marks = sc.nextInt();

        int bonusMarks = 5;
        int totalMarks = s1.marks + bonusMarks;

        System.out.println(totalMarks);
        sc.close();
    }
}