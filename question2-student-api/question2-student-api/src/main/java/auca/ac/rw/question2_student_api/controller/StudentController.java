package auca.ac.rw.question2_student_api.controller;

import auca.ac.rw.question2_student_api.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    
    private List<Student> students = new ArrayList<>();
    private Long nextId = 1L;

    // Initialize with sample data
    public StudentController() {
        students.add(new Student(nextId++, "John", "Doe", "john.doe@auca.ac.rw", "STU001", "Computer Science"));
        students.add(new Student(nextId++, "Jane", "Smith", "jane.smith@auca.ac.rw", "STU002", "Business Administration"));
        students.add(new Student(nextId++, "Mike", "Johnson", "mike.j@auca.ac.rw", "STU003", "Engineering"));
    }

    // GET all students
    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }

    // GET student by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // POST - Register new student
    @PostMapping
    public Student registerStudent(@RequestBody Student student) {
        student.setId(nextId++);
        students.add(student);
        return student;
    }

    // PUT - Update student
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student updatedStudent) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                updatedStudent.setId(id);
                students.set(i, updatedStudent);
                return updatedStudent;
            }
        }
        return null;
    }

    // DELETE student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        students.removeIf(student -> student.getId().equals(id));
        return "Student deleted successfully";
    }

    // GET students by major
    @GetMapping("/major/{major}")
    public List<Student> getStudentsByMajor(@PathVariable String major) {
        return students.stream()
                .filter(student -> student.getMajor().equalsIgnoreCase(major))
                .toList();
    }
}