package bd.edu.seu.studentmanagement.controller;

import bd.edu.seu.studentmanagement.model.Student;
import bd.edu.seu.studentmanagement.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> addStudent(@Valid @RequestBody Student student) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.addStudent(student));
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudentsUsingIterator();
    }

    @GetMapping("/sort/id")
    public List<Student> getStudentsSortedById() {
        return studentService.getStudentsSortedById();
    }

    @GetMapping("/sort/cgpa")
    public List<Student> getStudentsSortedByCgpaDescending() {
        return studentService.getStudentsSortedByCgpaDescending();
    }

    @GetMapping("/departments")
    public Set<String> getUniqueDepartments() {
        return studentService.getUniqueDepartments();
    }

    @GetMapping("/recent")
    public List<Student> getRecentStudents() {
        return studentService.getRecentStudents();
    }

    @GetMapping("/recent/peek")
    public Student peekRecentStudent() {
        return studentService.peekRecentStudent();
    }

    @PostMapping("/recent/pop")
    public Student popRecentStudent() {
        return studentService.popRecentStudent();
    }

    @PostMapping("/save")
    public Map<String, String> saveStudentsToFile() {
        return Map.of("message", studentService.saveStudentsToFile());
    }

    @PostMapping("/load")
    public Map<String, String> loadStudentsFromFile() {
        return Map.of("message", studentService.loadStudentsFromFile());
    }

    @ExceptionHandler({IllegalArgumentException.class, IllegalStateException.class})
    public ResponseEntity<Map<String, Object>> handleBadRequest(RuntimeException exception) {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("timestamp", LocalDateTime.now().toString());
        response.put("status", HttpStatus.BAD_REQUEST.value());
        response.put("error", exception.getMessage());
        return ResponseEntity.badRequest().body(response);
    }
}
