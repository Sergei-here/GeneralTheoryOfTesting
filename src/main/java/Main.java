public class Main {

    public static void main(String[] args) {

        // Создаём студента
        Student st1 = new Student("Пётр");

        // Добавляем ему оценки
        st1.addGrade(2);
        st1.addGrade(3);
        st1.addGrade(4);
        System.out.println("\nСтудент 1 с оценками");
        System.out.println(st1);
    }
}
