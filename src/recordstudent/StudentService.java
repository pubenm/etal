package recordstudent;

public class StudentService {
    // распечатка массива
    public static void printStudents() {
        System.out.println("\nСтуденты первого курса:");
        for (Student s : Student.students)
            System.out.println(s);
    }
}
