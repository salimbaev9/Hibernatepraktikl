package Reposirory.RepoImpl;

import Entity.Student;
import Reposirory.StudentRepository;
import config.HibernateConfig;
import jakarta.persistence.EntityManager;

import java.util.List;

public class StudentRepoImpl implements StudentRepository {
    private final EntityManager entityManager = HibernateConfig.getEntityManager();

    @Override
    public void saveStudent(Student student) {
        entityManager.getTransaction().begin();
        entityManager.persist(student);
        entityManager.getTransaction().commit();
        entityManager.close();
    }

    @Override
    public Student findById(Long id) {
        entityManager.getTransaction().begin();
        Student student = entityManager.find(Student.class, id);
        entityManager.getTransaction().commit();
        entityManager.close();
        return student;
    }

    @Override
    public List<Student> findAll() {
        entityManager.getTransaction().begin();
        List<Student> student = entityManager.createQuery("Select s from Student s ", Student.class).getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return student;
    }

    @Override
    public void updateStudent(Long id, Student student) {
        entityManager.getTransaction().begin();
        Student student1 = entityManager.find(Student.class,id);
        student1.setName(student.getName());
        student1.setAge(student.getAge());
        student1.setEmail(student.getEmail());
        entityManager.merge(student);
        entityManager.getTransaction().commit();
        entityManager.close();
    }

    @Override
    public void deleteStudent(Long id) {
        entityManager.getTransaction().begin();
        Student student = entityManager.find(Student.class, id);
        entityManager.persist(student);
        entityManager.getTransaction().commit();
        entityManager.close();

    }

    @Override
    public List<Student> findByAge(int age) {
        entityManager.getTransaction().begin();
        List<Student> students =entityManager.createQuery("Select s From Student s where age=:age", Student.class)
                .setParameter("age", age).getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return students;
    }

    @Override
    public List<Student> findByEmail(String email) {

        entityManager.getTransaction().begin();
        List<Student> students =entityManager.createQuery("Select s From Student s where email=:email", Student.class)
                .setParameter("email", email).getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return students;
    }

    @Override
    public List<Student> findByAgeBetween(int min, int max) {
        entityManager.getTransaction().begin();
        List<Student> students =entityManager.createQuery("select s from Student s where s.age between :minAge and :maxAge", Student.class)
                .setParameter("minAge", min).setParameter("maxAge",max).getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return students;
    }
}
