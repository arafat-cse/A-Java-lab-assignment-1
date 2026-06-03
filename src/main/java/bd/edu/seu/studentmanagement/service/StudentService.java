package bd.edu.seu.studentmanagement.service;

import bd.edu.seu.studentmanagement.model.Student;
import org.springframework.stereotype.Service;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Stack;

@Service
public class StudentService {

    private static final Path DATA_FILE = Path.of("data", "students.ser");
    private static final int RECENT_STUDENT_LIMIT = 3;

    private final List<Student> students = new ArrayList<>();
    private final Stack<Student> recentStudents = new Stack<>();

    public Student addStudent(Student student) {
        boolean idExists = students.stream().anyMatch(existing -> existing.getId() == student.getId());
        if (idExists) {
            throw new IllegalArgumentException("Student with id " + student.getId() + " already exists");
        }

        students.add(student);
        recentStudents.push(student);
        if (recentStudents.size() > RECENT_STUDENT_LIMIT) {
            recentStudents.remove(0);
        }
        return student;
    }

    public List<Student> getAllStudentsUsingIterator() {
        List<Student> result = new ArrayList<>();
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            result.add(iterator.next());
        }
        return result;
    }

    public List<Student> getStudentsSortedById() {
        List<Student> sortedStudents = new ArrayList<>(students);
        Collections.sort(sortedStudents);
        return sortedStudents;
    }

    public List<Student> getStudentsSortedByCgpaDescending() {
        List<Student> sortedStudents = new ArrayList<>(students);
        sortedStudents.sort(Comparator.comparingDouble(Student::getCgpa).reversed());
        return sortedStudents;
    }

    public Set<String> getUniqueDepartments() {
        Set<String> departments = new HashSet<>();
        for (Student student : students) {
            departments.add(student.getDepartment());
        }
        return departments;
    }

    public List<Student> getRecentStudents() {
        return new ArrayList<>(recentStudents);
    }

    public Student peekRecentStudent() {
        if (recentStudents.empty()) {
            throw new IllegalStateException("Recent student stack is empty");
        }
        return recentStudents.peek();
    }

    public Student popRecentStudent() {
        if (recentStudents.empty()) {
            throw new IllegalStateException("Recent student stack is empty");
        }
        return recentStudents.pop();
    }

    public String saveStudentsToFile() {
        try {
            Files.createDirectories(DATA_FILE.getParent());
            try (ObjectOutputStream outputStream = new ObjectOutputStream(Files.newOutputStream(DATA_FILE))) {
                outputStream.writeObject(students);
            }
            return "Saved " + students.size() + " student(s) to " + DATA_FILE;
        } catch (IOException exception) {
            throw new IllegalStateException("Could not save students: " + exception.getMessage(), exception);
        }
    }

    @SuppressWarnings("unchecked")
    public String loadStudentsFromFile() {
        if (Files.notExists(DATA_FILE)) {
            throw new IllegalStateException("No saved file found at " + DATA_FILE);
        }

        try (ObjectInputStream inputStream = new ObjectInputStream(Files.newInputStream(DATA_FILE))) {
            Object restoredObject = inputStream.readObject();
            if (!(restoredObject instanceof List<?> restoredList)) {
                throw new IllegalStateException("Saved file does not contain a student list");
            }

            students.clear();
            recentStudents.clear();
            students.addAll((List<Student>) restoredList);
            rebuildRecentStudentStack();
            return "Loaded " + students.size() + " student(s) from " + DATA_FILE;
        } catch (EOFException exception) {
            throw new IllegalStateException("Saved file is empty", exception);
        } catch (IOException | ClassNotFoundException exception) {
            throw new IllegalStateException("Could not load students: " + exception.getMessage(), exception);
        }
    }

    private void rebuildRecentStudentStack() {
        int startIndex = Math.max(0, students.size() - RECENT_STUDENT_LIMIT);
        for (int index = startIndex; index < students.size(); index++) {
            recentStudents.push(students.get(index));
        }
    }
}
