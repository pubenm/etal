package recordstudent;

public class Main {
    public static void main(String[] args) {
        cycle:
        while (true) {
            System.out.println("\n1. Заполнить массив");
            System.out.println("2. Распечатать");
            System.out.println("3. Сколько человек нуждаются в общежитии");
            System.out.println("4. Студенты, изучавшие французский в техникуме");
            System.out.println("5. Упорядочить студентов по фамилиям");
            System.out.println("6. Выход");
            System.out.print("Выберите пункт меню (1..6) : ");
            int c = Student.readInt();
            switch (c) {
                //изменение со второго компьютера
                case 1: StudentService.fillStudents(); break;
                case 2: StudentService.printStudents(); break;
                case 3: StudentService.printDormCount(); break;
                case 4: StudentService.printFrenchFromTechnikum(); break;
                case 5: StudentService.sortBySurname(); break;
                case 6: break cycle;
                default: System.out.println("Нет такого пункта меню");
            }
        }
    }
}
