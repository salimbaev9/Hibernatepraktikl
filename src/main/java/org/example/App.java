package org.example;

import Entity.Student;
import Service.ServiceImpl.StudentServiceImpl;
import Service.StudentService;
import config.HibernateConfig;

/**
 * Hello world!
 *
 */
public class App {
    public static void main( String[] args ) {
//        System.out.println(HibernateConfig.getEntityManager());
 StudentService studentService = new StudentServiceImpl();
//studentService.saveStudent(new Student("Ismayl",18,"Ismail@gmayl.com"));
//studentService.saveStudent(new Student("Rachid",19,"rach@gmayl.com"));
//        System.out.println(studentService.findById(1L));
//        System.out.println(studentService.findAll());
//studentService.updateStudent(1L, new Student("munar ",19,"munar@gmail.com"));
//        System.out.println(studentService.findByAge(19));
//        System.out.println(studentService.findByEmail("rach@gmayl.com"));
//        System.out.println(studentService.findByAgeBetween(15, 25));
    }
}
