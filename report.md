# Short Report: AOOP Assignment 1

## Project Summary

This project is a Java Spring Boot RESTful Student Management System. It stores student objects in an `ArrayList` and exposes REST APIs for adding, viewing, sorting, department filtering, recent-student stack operations, and file serialization.

## Java Collections Used

`ArrayList<Student>` stores all student records.

`Iterator<Student>` is used to view all students by traversing the list.

`Comparable<Student>` is implemented in the `Student` class to sort students by ID in ascending order.

`Comparator<Student>` is used to sort students by CGPA in descending order.

`HashSet<String>` is used to return unique department names.

`Stack<Student>` is used to manage the last three added students. New students are pushed onto the stack. `peek` returns the latest student without removing it, and `pop` removes the latest student from the stack.

## Serialization

The project uses Java object serialization to save the student list into `data/students.ser`.

`ObjectOutputStream` writes the `ArrayList<Student>` object to the file.

`ObjectInputStream` reads the saved object from the file and restores it into memory.

The `Student` class implements `Serializable`, which allows student objects to be converted into bytes and saved to a file.

## Byte Streams vs. Character Streams

Byte streams handle raw binary data. They are useful for images, audio files, PDF files, and serialized Java objects. Examples include `FileInputStream`, `FileOutputStream`, `ObjectInputStream`, and `ObjectOutputStream`.

Example:

```java
ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream("students.ser"));
output.writeObject(students);
```

Character streams handle text data as characters. They are useful for reading and writing text files such as `.txt`, `.csv`, and `.json`. Examples include `FileReader`, `FileWriter`, `BufferedReader`, and `BufferedWriter`.

Example:

```java
BufferedWriter writer = new BufferedWriter(new FileWriter("students.txt"));
writer.write("CSE Department");
writer.close();
```

In this assignment, serialization uses byte streams because Java objects are saved in binary form.

## Testing

All endpoints should be tested using Postman. Screenshots should include add student, view all, sort by ID, sort by CGPA, unique departments, stack operations, save, and load APIs.
