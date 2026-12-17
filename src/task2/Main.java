package task2;

import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        List<Student> students = StudentReader.readStudents("studentsEN_1.txt");
        System.out.println("Number of students loaded: " + students.size());

        System.out.println();
        System.out.println("1) Students with a grade of 5:");
        students.stream()
                .filter(student -> student.getScore() == 5)
                .forEach(student -> System.out.println(student));

        double average = students.stream()
                .mapToInt(Student::getScore)
                .average()
                .orElse(0);
        System.out.println();
        System.out.println("2) Average of all students' grades: " + String.format(Locale.US, "%.2f", average));

        long countOfFives = students.stream()
                .filter(student -> student.getScore() == 5)
                .count();
        System.out.println();
        System.out.println("3) Number of students with a grade of 5: " + countOfFives);
    }
}