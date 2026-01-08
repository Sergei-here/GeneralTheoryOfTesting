import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@ToString
@EqualsAndHashCode
public class Student {

    @Getter
    @Setter
    private String name;
    private List<Integer> grades = new ArrayList<>();

    @Getter
    @Setter
    private GradeCheck gradeCheck;

    public Student(String name, GradeCheck gradeCheck) {
        this.name = name;
        this.gradeCheck = gradeCheck;
    }

    public List<Integer> getGrades() {
        return new ArrayList<>(grades);
    }

    public void addGrade(int grade) {
        if (!gradeCheck.checkGrade(grade)) {
            throw new IllegalArgumentException(grade + " is wrong grade");
        }
        grades.add(grade);
    }

    public int rating() {
        int sum = grades.stream().mapToInt(x -> x).sum();
        return gradeCheck.calculateRating(sum);
    }

    public void setGradeCheck(GradeCheck gradeCheck) {
        this.gradeCheck = gradeCheck;
    }
}