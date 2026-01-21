import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StudentTests {

    @Mock
    private GradeCheck gradeCheckMock; // Заглушка Mockito

    @Test
    void testValidGrades() {

        Student student = new Student("Тест", gradeCheckMock);

        // Настраиваем заглушку: для валидных оценок (2-5) возвращаем true
        when(gradeCheckMock.checkGrade(2)).thenReturn(true);
        when(gradeCheckMock.checkGrade(3)).thenReturn(true);
        when(gradeCheckMock.checkGrade(4)).thenReturn(true);
        when(gradeCheckMock.checkGrade(5)).thenReturn(true);

        // Act
        student.addGrade(2); // нижняя граница
        student.addGrade(3);
        student.addGrade(4);
        student.addGrade(5); // верхняя граница

        // Assert
        List<Integer> grades = student.getGrades();
        assertEquals(4, grades.size(), "Должно быть 4 оценки");
        assertTrue(grades.contains(2), "Должна быть оценка 2");
        assertTrue(grades.contains(3), "Должна быть оценка 3");
        assertTrue(grades.contains(4), "Должна быть оценка 4");
        assertTrue(grades.contains(5), "Должна быть оценка 5");
    }

    @Test
    void testInvalidGrades() {
        // Arrange
        Student student = new Student("Тест", gradeCheckMock);

        // Настраиваем заглушку: для невалидных оценок возвращаем false
        when(gradeCheckMock.checkGrade(1)).thenReturn(false);
        when(gradeCheckMock.checkGrade(6)).thenReturn(false);
        when(gradeCheckMock.checkGrade(0)).thenReturn(false);
        when(gradeCheckMock.checkGrade(-5)).thenReturn(false);
        when(gradeCheckMock.checkGrade(100)).thenReturn(false);

        // Act & Assert - проверяем исключения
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

        // Проверяем, что после всех попыток список пуст
        assertTrue(student.getGrades().isEmpty(),
                "После попыток добавления невалидных оценок список должен оставаться пустым");

        // Проверяем вызовы заглушки
        verify(gradeCheckMock).checkGrade(1);
        verify(gradeCheckMock).checkGrade(6);
        verify(gradeCheckMock).checkGrade(0);
        verify(gradeCheckMock).checkGrade(-5);
        verify(gradeCheckMock).checkGrade(100);
        verifyNoMoreInteractions(gradeCheckMock);
    }

    @Test
    void testErrorMessageForInvalidGrade() {
        // Arrange
        Student student = new Student("Тест", gradeCheckMock);
        when(gradeCheckMock.checkGrade(7)).thenReturn(false);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> student.addGrade(7)
        );

        assertEquals("7 is wrong grade", exception.getMessage(),
                "Сообщение об ошибке должно содержать неправильную оценку");

        verify(gradeCheckMock).checkGrade(7);
    }
}