package controller;

import java.util.ArrayList;
import java.util.List;
import model.Student;

public class StudentController {
    List<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public List<Student> getAllStudents() {
        return students;
    }
}
