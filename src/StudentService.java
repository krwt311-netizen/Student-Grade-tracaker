import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentService {

    // HashMap to store students
    // Key = student ID (Integer)
    // Value = Student object
    private Map<Integer, Student> students = new HashMap<>();
    
    private int nextId = 1; // auto increment ID like a database

    // ── ADD STUDENT ──
    public Student addStudent(String name) {
        Student student = new Student(nextId, name);
        students.put(nextId, student);
        nextId++;
        return student;
    }

    // ── GET ALL STUDENTS ──
    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    // ── GET ONE STUDENT BY ID ──
    public Student getStudent(int id) {
        return students.get(id); // returns null if not found
    }

    // ── ADD GRADE TO A STUDENT ──
    public boolean addGrade(int studentId, double grade) {
        Student student = students.get(studentId);
        if (student == null) {
            return false; // student not found
        }
        student.addGrade(grade);
        return true;
    }

    // ── DELETE STUDENT ──
    public boolean deleteStudent(int id) {
        if (!students.containsKey(id)) {
            return false; // not found
        }
        students.remove(id);
        return true;
    }
}