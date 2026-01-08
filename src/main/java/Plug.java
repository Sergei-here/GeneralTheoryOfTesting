public class Plug implements GradeCheck {

    @Override
    public boolean checkGrade(int grade) {
        return grade >= 2 && grade <= 5;
    }

    @Override
    public int calculateRating(int sum) {
        if (sum <= 10) return 3;
        if (sum <= 20) return 2;
        return 1;
    }
}
