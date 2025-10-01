import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int size;
        do {
            System.out.print("Enter number of students (<= 30): ");
            size = scanner.nextInt();
            if (size > 30) {
                System.out.println("Size should not exceed 30!");
            }
        } while (size > 30);

        Student[] students = new Student[size];

        for (int i = 0; i < size; i++) {
            scanner.nextLine();
            System.out.print("Enter name of student " + (i + 1) + ": ");
            String name = scanner.nextLine();
            System.out.print("Enter mark of student " + (i + 1) + ": ");
            int mark = scanner.nextInt();

            students[i] = new Student(name, mark);
        }

        int count = 0;
        System.out.println("\nList of students:");
        for (Student s : students) {
            System.out.println(s.getName() + " - mark: " + s.getMark());
            if (s.isPassed()) {
                count++;
            }
        }

        System.out.println("\nThe number of students passing the exam is " + count);
    }
}
