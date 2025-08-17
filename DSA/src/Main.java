import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size, times = 0;
        System.out.print("Enter the number of students: ");
        size = scanner.nextInt();
        scanner.nextLine();

        MyArrayList<Student> students = new MyArrayList<>(size);

        //enter students!
        while(times < size) {
            System.out.print("Enter the cne: ");
            String cne = scanner.nextLine();

            System.out.print("Enter the full name: ");
            String fullName = scanner.nextLine();

            Student student = new Student(cne, fullName);
            System.out.print("Enter student marks: ");

            String marks = scanner.nextLine();

            double[] newMarks = Arrays.stream(marks.split(" "))
                    .mapToDouble(Double::parseDouble)
                    .toArray();

            student.setMarks(newMarks);
            times++;
            students.add(student);
        }

        for(Student student : students) {
            System.out.println(student);
        }
    }
}