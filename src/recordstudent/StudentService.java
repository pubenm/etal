package recordstudent;

public class StudentService {
    public  static Student[] students;

    static {
        students = new Student[]{
                new Student("Иванов", true, "техникум", "французский"),
                new Student("Петров", false, "школа", "английский"),
                new Student("Сидорова", true, "техникум", "французский"),
                new Student("Алексеев", true, "колледж", "немецкий"),
                new Student("Кузнецова", false, "техникум", "английский"),
                new Student("Белов", true, "школа", "французский")
        };
    }

    // распечатка массива
    public static void printStudents() {
        System.out.println("\nСтуденты первого курса:");
        for (Student s : students)
            System.out.println(s);
    }

    public static void printDormCount() {
        int count = 0;
        for (Student s : students)
            if (s.isNeedDorm())
                count++;
        System.out.println("\nВ общежитии нуждаются: " + count + " чел.");
    }

    public static void printFrenchFromTechnikum() {
        System.out.println("\nИзучали французский язык в техникуме:");
        boolean found = false;
        for (Student s : students) {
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
        for (int i = 0; i < students.length - 1; i++)
            for (int j = 0; j < students.length - 1 - i; j++)
                if (students[j].getSurname().compareToIgnoreCase(
                        students[j + 1].getSurname()) > 0) {
                    Student tmp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = tmp;
                }
        System.out.println("\nСписок, упорядоченный по фамилиям:");
        for (Student s : students)
            System.out.println(s);
    }

    // заполнение массива
    public static void fillStudents() {
        int n;
        do {
            System.out.print("Введите количество студентов : ");
            n = Student.readInt();
        } while (n <= 0);
        students = new Student[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Студент " + (i + 1) + " =>");
            students[i] = new Student();
        }
    }
}
