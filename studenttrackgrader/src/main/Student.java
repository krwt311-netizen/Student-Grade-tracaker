import java.util.List;
import java.util.ArrayList;

public class Student {

    private int id;
    private String name;
    private List<Double> grades;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.grades = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public List<Double> getGrades() { return grades; }

    public void addGrade(double grade) {
        grades.add(grade);
    }

    public double getAverage() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        double total = 0;
        for (double grade : grades) {
            total = total + grade;
        }
        return total / grades.size();
    }

  
    public boolean isPassed() {
        return getAverage() >= 50;
    }
}