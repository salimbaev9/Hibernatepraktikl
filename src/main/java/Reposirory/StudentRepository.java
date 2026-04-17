package Reposirory;

import Entity.Student;

import java.util.List;

public interface StudentRepository {

    void saveStudent(Student student);

    Student findById(Long id);

    List<Student> findAll();

    void updateStudent(Long id, Student student);

    void deleteStudent(Long id);

    List<Student> findByAge(int age);

    List<Student> findByEmail(String email);

    List<Student> findByAgeBetween(int min, int max);
}
