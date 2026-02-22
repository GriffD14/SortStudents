package students;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentDriver {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("Enter 10 students.\n");

        for (int i = 1; i <= 10; i++) {

            System.out.println("Student " + i);

            System.out.print("Roll Number: ");
            int rollno = input.nextInt();
            input.nextLine();

            System.out.print("Name: ");
            String name = input.nextLine();

            System.out.print("Address: ");
            String address = input.nextLine();

            students.add(new Student(rollno, name, address));
            System.out.println();
        }

        System.out.println("Original List:");
        print(students);

        SelectionSort.sort(students, new NameComparator());
        System.out.println("\nSorted by Name:");
        print(students);

        SelectionSort.sort(students, new RollComparator());
        System.out.println("\nSorted by Roll Number:");
        print(students);

        input.close();
    }

    private static void print(ArrayList<Student> list) {
        for (Student s : list) {
            System.out.println(s);
        }
    }
}