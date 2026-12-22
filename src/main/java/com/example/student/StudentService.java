package com.example.student;
import java.util.List;

public class StudentService {
    public double average(List<Student> students) {
        return students.stream().mapToDouble(Student::grade).average().orElse(0);
    }
    public long countPassed(List<Student> students) {
        return students.stream().filter(Student::isPassed).count();
    }
    // Exemple volontaire de code smell a identifier pendant le TP.
    public String result(Student student) {
        if (student.isPassed()) { return "Admis"; } else { return "Non admis"; }
    }
}
