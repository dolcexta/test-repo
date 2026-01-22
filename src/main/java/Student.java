import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Student {
    private String name;
    private final List<Integer> grades;


    public Student(String name, int... grades) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым или null");
        }
        this.name = name.trim();

        this.grades = new ArrayList<>();
        if (grades != null) {
            for (int grade : grades) {
                addGrade(grade);
            }
        }
    }


    public void addGrade(int grade) {
        if (grade < 2 || grade > 5) {
            throw new IllegalArgumentException("Оценка должна быть в диапазоне от 2 до 5");
        }
        this.grades.add(grade);
    }

    public List<Integer> getGrades() {
        return Collections.unmodifiableList(new ArrayList<>(this.grades));
    }

    public String getName() {
        return name;
    }

   @Override
    public String toString() {
        return name + ": " + grades.toString();
    }
}