package recordstudent;

public class StudentService {
    // распечатка массива
    public static void printStudents() {
        System.out.println("\nСтуденты первого курса:");
        for (Student s : Student.students)
            System.out.println(s);
    }

    public static void printDormCount() {
        int count = 0;
        for (Student s : Student.students)
            if (s.isNeedDorm())
                count++;
        System.out.println("\nВ общежитии нуждаются: " + count + " чел.");
    }
}
