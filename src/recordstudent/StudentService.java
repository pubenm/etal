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

    public static void sortBySurname() {
        for (int i = 0; i < Student.students.length - 1; i++)
            for (int j = 0; j < Student.students.length - 1 - i; j++)
                if (Student.students[j].getSurname().compareToIgnoreCase(
                        Student.students[j + 1].getSurname()) > 0) {
                    Student tmp = Student.students[j];
                    Student.students[j] = Student.students[j + 1];
                    Student.students[j + 1] = tmp;
                }
        System.out.println("\nСписок, упорядоченный по фамилиям:");
        for (Student s : Student.students)
            System.out.println(s);
    }

    // заполнение массива
    public static void fillStudents() {
        int n;
        do {
            System.out.print("Введите количество студентов : ");
            n = Student.readInt();
        } while (n <= 0);
        Student.students = new Student[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Студент " + (i + 1) + " =>");
            Student.students[i] = new Student();
        }
    }
}
