package javastuff;

import java.util.Scanner;

public class StudentsArray {
    public static void main(String[] args) {
        Scanner myInput = new Scanner(System.in);
        System.out.print("What size is your class: ");
        int numberOfStudents = myInput.nextInt();
        int[] grades = new int[numberOfStudents];
        for (int i = 0; i < numberOfStudents; i++) {
            System.out.print("What is the grade of student " + i + ": ");
            int currentGrade = myInput.nextInt();
            grades[i] = currentGrade; // <-- this is insertion into the array
            // at location i
        }
        System.out.println("Now printing all the grades...");
        for (int i = 0; i < numberOfStudents; i++) {
            System.out.println("grade of student " + i + " is " + grades[i]);
        }
    }
}
