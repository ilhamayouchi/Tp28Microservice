package com.example.student;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {
    private final StudentService service = new StudentService();
    @Test void average() { assertEquals(12.0, service.average(List.of(new Student("Ali", 8), new Student("Sara", 16)))); }
    @Test void passed() { assertEquals(1, service.countPassed(List.of(new Student("Ali", 8), new Student("Sara", 16)))); }
    @Test void invalidGrade() { assertThrows(IllegalArgumentException.class, () -> new Student("Ali", 21)); }
    @Test void emptyList() { assertEquals(0.0, service.average(List.of())); }
}
