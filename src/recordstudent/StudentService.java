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

    public static void printFrenchFromTechnikum() {
        System.out.println("\nИзучали французский язык в техникуме:");
        boolean found = false;
        for (Student s : Student.students) {
            if (s.getSchool().equalsIgnoreCase("техникум")
                    && s.getLanguage().equalsIgnoreCase("французский")) {
                System.out.println(s);
                found = true;
            }
        }
        if (!found)
            System.out.println("\tТаких студентов нет");
    }
}
