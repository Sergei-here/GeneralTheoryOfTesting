import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class Test {

    @org.junit.jupiter.api.Test
    void testValidGrades() {
        GradeCheck plug = new Plug();
        Student student = new Student("Тест", plug);

        student.addGrade(2); // нижняя граница
        student.addGrade(3);
        student.addGrade(4);
        student.addGrade(5); // верхняя граница

        List<Integer> grades = student.getGrades();
        assertEquals(4, grades.size(), "Должно быть 4 оценки");
        assertTrue(grades.contains(2), "Должна быть оценка 2");
        assertTrue(grades.contains(3), "Должна быть оценка 3");
        assertTrue(grades.contains(4), "Должна быть оценка 4");
        assertTrue(grades.contains(5), "Должна быть оценка 5");
    }

    @org.junit.jupiter.api.Test
    void testInvalidGrades() {
        GradeCheck plug = new Plug();
        Student student = new Student("Тест", plug);

        // 1 - ниже допустимого
        assertThrows(IllegalArgumentException.class, () -> {
            student.addGrade(1);
        }, "Оценка 1 должна вызывать исключение");

        // 6 - выше допустимого
        assertThrows(IllegalArgumentException.class, () -> {
            student.addGrade(6);
        }, "Оценка 6 должна вызывать исключение");

        // 0 - ниже допустимого
        assertThrows(IllegalArgumentException.class, () -> {
            student.addGrade(0);
        }, "Оценка 0 должна вызывать исключение");

        // Отрицательные числа
        assertThrows(IllegalArgumentException.class, () -> {
            student.addGrade(-5);
        }, "Отрицательная оценка должна вызывать исключение");

        // Большие числа
        assertThrows(IllegalArgumentException.class, () -> {
            student.addGrade(100);
        }, "Оценка 100 должна вызывать исключение");
        System.out.println(student);

        // Проверяем, что после всех попыток список пуст
        assertTrue(student.getGrades().isEmpty(),

                "После попыток добавления невалидных оценок список должен оставаться пустым");
        System.out.println(student);
    }

}