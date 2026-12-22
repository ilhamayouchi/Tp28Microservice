package com.example.student;

public record Student(String name, double grade) {
    public Student {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Nom obligatoire");
        if (!Double.isFinite(grade) || grade < 0 || grade > 20) throw new IllegalArgumentException("Note invalide");
    }
    public boolean isPassed() { return grade >= 10; }
}
