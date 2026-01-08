public class Main {
    public static void main(String[] args) {
        // Создаем студента с заглушкой
        GradeCheck plug = new Plug();
        Student student = new Student("Иван", plug);

        // Добавляем оценки
        student.addGrade(3); // Валидная оценка
        student.addGrade(4); // Валидная оценка

        try {
            student.addGrade(1); // Невалидная оценка
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Получаем рейтинг
        System.out.println("Рейтинг студента: " + student.rating());
        System.out.println("Оценки: " + student.getGrades());
    }
}