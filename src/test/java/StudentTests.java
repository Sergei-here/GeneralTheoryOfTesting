import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StudentTests {

    private Student st1;
    private Student st2;

    @BeforeEach
    public void setUp() {
        // Создаём свежих студентов перед каждым тестом
        st1 = new Student("Пётр");
        st2 = new Student("Маша");

        st1.addGrade(2);
        st1.addGrade(3);
        st1.addGrade(4);

        st2.addGrade(3);
        st2.addGrade(4);
        st2.addGrade(5);
    }

    @Test
    @DisplayName("Конструктор Student")
    public void testConstructor() {
        Student student = new Student("Иван");
        assertEquals("Иван", student.getName());
        assertTrue(student.getGrades().isEmpty());
    }

    @Test
    @DisplayName("Получение имени студента")
    public void testGetName() {
        assertEquals("Пётр", st1.getName());
        assertEquals("Маша", st2.getName());
    }

    @Test
    @DisplayName("Изменение имени студента")
    public void testSetName() {
        st1.setName("Коля");
        assertEquals("Коля", st1.getName());

        st1.setName(null);
        assertNull(st1.getName());
    }

    @Test
    @DisplayName("Добавление корректных оценок")
    public void testAddValidGrades() {
        Student student = new Student("Тест");

        student.addGrade(2); // минимальная
        student.addGrade(5); // максимальная
        student.addGrade(3); // средняя
        student.addGrade(4); // средняя

        assertEquals(4, student.getGrades().size());
        assertTrue(student.getGrades().containsAll(Arrays.asList(2, 3, 4, 5)));
    }

    @Test
    @DisplayName("Добавление некорректной оценки (слишком низкой)")
    public void testAddTooLowGrade() {
        Student student = new Student("Тест");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> student.addGrade(1)
        );
        assertTrue(exception.getMessage().contains("1 is wrong grade"));
    }

    @Test
    @DisplayName("Добавление некорректной оценки (слишком высокой)")
    public void testAddTooHighGrade() {
        Student student = new Student("Тест");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> student.addGrade(6)
        );
        assertTrue(exception.getMessage().contains("6 is wrong grade"));
    }

    @Test
    @DisplayName("Добавление некорректной оценки (отрицательной)")
    public void testAddNegativeGrade() {
        Student student = new Student("Тест");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> student.addGrade(-1)
        );
        assertTrue(exception.getMessage().contains("-1 is wrong grade"));
    }

    @Test
    @DisplayName("Equals: одинаковые студенты")
    public void testEqualsSameStudents() {
        Student student1 = new Student("Иван");
        student1.addGrade(5);
        student1.addGrade(4);

        Student student2 = new Student("Иван");
        student2.addGrade(5);
        student2.addGrade(4);

        assertTrue(student1.equals(student2));
        assertTrue(student2.equals(student1)); // симметричность
    }

    @Test
    @DisplayName("Equals: разные имена")
    public void testEqualsDifferentNames() {
        Student student1 = new Student("Иван");
        Student student2 = new Student("Петр");

        assertFalse(student1.equals(student2));
    }

    @Test
    @DisplayName("Equals: разные оценки")
    public void testEqualsDifferentGrades() {
        Student student1 = new Student("Иван");
        student1.addGrade(5);

        Student student2 = new Student("Иван");
        student2.addGrade(4);

        assertFalse(student1.equals(student2));
    }

    @Test
    @DisplayName("Equals: один студент null")
    public void testEqualsWithNull() {
        assertFalse(st1.equals(null));
    }

    @Test
    @DisplayName("Equals: сравнение с другим классом")
    public void testEqualsDifferentClass() {
        assertFalse(st1.equals("строка"));
        assertFalse(st1.equals(123));
    }

    @Test
    @DisplayName("Equals: сравнение с самим собой")
    public void testEqualsSameObject() {
        Student student = new Student("Иван");
        assertTrue(student.equals(student));
    }

    @Test
    @DisplayName("HashCode: одинаковые объекты - одинаковый хэш")
    public void testHashCodeConsistency() {
        Student student1 = new Student("Иван");
        student1.addGrade(5);

        Student student2 = new Student("Иван");
        student2.addGrade(5);

        assertEquals(student1.hashCode(), student2.hashCode());
    }

    @Test
    @DisplayName("HashCode: разные студенты - разные хэши (скорее всего)")
    public void testHashCodeDifferentStudents() {
        // Не гарантировано, но очень вероятно
        assertNotEquals(st1.hashCode(), st2.hashCode());
    }


    @Test
    @DisplayName("Проверка GetGrades")
    public void checkGetGrades() {

        System.out.println("\n Оценки студента 1");
        System.out.println(st1.getGrades());

        System.out.println("\n Оценки студента 2");
        System.out.println(st2.getGrades());
    }


    @Test
    @DisplayName("Проверка инкапсуляции")
    public void checkEncapsulation() {
        // Сохраняем исходные оценки
        List<Integer> originalGrades = new ArrayList<>(st1.getGrades());
        int originalSize = originalGrades.size();

        // Получаем копию списка оценок
        List<Integer> gradesCopy = st1.getGrades();

        // Пытаемся изменить копию
        gradesCopy.add(5); // Добавляем новую оценку в копию
        gradesCopy.remove(0); // Удаляем первый элемент из копии

        // Проверяем, что оригинальный список у студента НЕ изменился
        assertEquals(originalSize, st1.getGrades().size(),
                "Размер списка оценок у студента не должен измениться");

        assertEquals(originalGrades, st1.getGrades(),
                "Список оценок у студента должен остаться неизменным");

        // Дополнительная проверка: убедимся, что это разные объекты
        assertNotSame(gradesCopy, st1.getGrades(),
                "Метод getGrades() должен возвращать новый список, а не оригинальный");
    }
}

