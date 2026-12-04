package recordstudent;

import java.util.Scanner;

    public class Student {
        // поля класса
        private String surname;   // фамилия
        private boolean needDorm; // нуждается ли в общежитии
        private String school;    // что окончил (школа, техникум, колледж...)
        private String language;  // какой язык изучал

        private static final Scanner SC = new Scanner(System.in);
        private static recordstudent.Student[] students;

        // статический блок: начальная инициализация массива
        static {
            students = new recordstudent.Student[] {
                    new recordstudent.Student("Иванов", true, "техникум", "французский"),
                    new recordstudent.Student("Петров", false, "школа", "английский"),
                    new recordstudent.Student("Сидорова", true, "техникум", "французский"),
                    new recordstudent.Student("Алексеев", true, "колледж", "немецкий"),
                    new recordstudent.Student("Кузнецова", false, "техникум", "английский"),
                    new recordstudent.Student("Белов", true, "школа", "французский")
            };
        }

        // конструктор с параметрами
        public Student(String surname, boolean needDorm,
                       String school, String language) {
            this.setSurname(surname);
            this.setNeedDorm(needDorm);
            this.setSchool(school);
            this.setLanguage(language);
        }

        // конструктор с вводом данных с клавиатуры
        public Student() {
            do {
                System.out.print("Фамилия : ");
                setSurname(SC.nextLine());
            } while (surname == null);

            boolean ok = false;
            while (!ok) {
                System.out.print("\tНужно общежитие (да/нет) : ");
                String a = SC.nextLine().trim().toLowerCase();
                if (a.equals("да") || a.equals("нет")) {
                    setNeedDorm(a.equals("да"));
                    ok = true;
                } else {
                    System.out.println("Недопустимое значение !");
                }
            }

            do {
                System.out.print("\tЧто окончил (школа/техникум/колледж) : ");
                setSchool(SC.nextLine());
            } while (school == null);

            do {
                System.out.print("\tИзучавшийся язык : ");
                setLanguage(SC.nextLine());
            } while (language == null);
        }

        // метод toString
        @Override
        public String toString() {
            return String.format(
                    " Студент: %-12s общежитие: %-4s окончил: %-10s язык: %s",
                    surname, needDorm ? "да" : "нет", school, language);
        }

        // геттеры и сеттеры с проверкой значений
        public String getSurname() {
            return surname;
        }

        public void setSurname(String surname) {
            if (surname == null || surname.trim().isEmpty())
                System.out.println("Недопустимое значение !");
            else
                this.surname = surname.trim();
        }

        public boolean isNeedDorm() {
            return needDorm;
        }

        public void setNeedDorm(boolean needDorm) {
            this.needDorm = needDorm;
        }

        public String getSchool() {
            return school;
        }

        public void setSchool(String school) {
            if (school == null || school.trim().isEmpty())
                System.out.println("Недопустимое значение !");
            else
                this.school = school.trim();
        }

        public String getLanguage() {
            return language;
        }

        public void setLanguage(String language) {
            if (language == null || language.trim().isEmpty())
                System.out.println("Недопустимое значение !");
            else
                this.language = language.trim();
        }

        // ---------- статические методы ----------

        // ввод целого числа с проверкой
        public static int readInt() {
            while (true) {
                try {
                    return Integer.parseInt(SC.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.print("Введите целое число : ");
                }
            }
        }

        // заполнение массива
        public static void fillStudents() {
            int n;
            do {
                System.out.print("Введите количество студентов : ");
                n = readInt();
            } while (n <= 0);
            students = new recordstudent.Student[n];
            for (int i = 0; i < n; i++) {
                System.out.println("Студент " + (i + 1) + " =>");
                students[i] = new recordstudent.Student();
            }
        }

        // распечатка массива
        public static void printStudents() {
            System.out.println("\nСтуденты первого курса:");
            for (recordstudent.Student s : students)
                System.out.println(s);
        }

        // a) сколько человек нуждаются в общежитии
        public static void printDormCount() {
            int count = 0;
            for (recordstudent.Student s : students)
                if (s.isNeedDorm())
                    count++;
            System.out.println("\nВ общежитии нуждаются: " + count + " чел.");
        }

        // b) студенты, изучавшие французский язык в техникуме
        public static void printFrenchFromTechnikum() {
            System.out.println("\nИзучали французский язык в техникуме:");
            boolean found = false;
            for (recordstudent.Student s : students) {
                if (s.getSchool().equalsIgnoreCase("техникум")
                        && s.getLanguage().equalsIgnoreCase("французский")) {
                    System.out.println(s);
                    found = true;
                }
            }
            if (!found)
                System.out.println("\tТаких студентов нет");
        }

        // c) сортировка по фамилиям (пузырьком)
        public static void sortBySurname() {
            for (int i = 0; i < students.length - 1; i++)
                for (int j = 0; j < students.length - 1 - i; j++)
                    if (students[j].getSurname().compareToIgnoreCase(
                            students[j + 1].getSurname()) > 0) {
                        recordstudent.Student tmp = students[j];
                        students[j] = students[j + 1];
                        students[j + 1] = tmp;
                    }
            System.out.println("\nСписок, упорядоченный по фамилиям:");
            for (recordstudent.Student s : students)
                System.out.println(s);
        }
    }


