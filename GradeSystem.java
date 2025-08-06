import java.util.Scanner;

class Student {
    String name;
    int[] marks = new int[5];
    double average;
    char grade;

    void inputDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student name: ");
        name = sc.nextLine();
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter mark for subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }
    }

    void calculateAverage() {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        average = sum / 5.0;
    }

    void assignGrade() {
        if (average >= 90) {
            grade = 'A';
        } else if (average >= 80) {
            grade = 'B';
        } else if (average >= 70) {
            grade = 'C';
        } else if (average >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }
    }

    void displayResult() {
        System.out.println("Student Name: " + name);
        System.out.println("Marks:");
        for (int i = 0; i < 5; i++) {
            System.out.println(" Subject " + (i + 1) + ": " + marks[i]);
        }
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
    }
}

public class GradeSystem {
    public static void main(String[] args) {
        Student student = new Student();
        student.inputDetails();
        student.calculateAverage();
        student.assignGrade();
        student.displayResult();
    }
}
