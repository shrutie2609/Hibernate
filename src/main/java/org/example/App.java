package org.example;

import entities.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import util.HibernateUtil;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        System.out.println("Hello World!111");

        Student student = new Student();
        student.setName("Anne frank 9");
        student.setCollege("UTU");
        student.setFatherName("AD Patel");
        student.setActive(true);
        student.setPhone("1234567889");
        student.setAbout("okayy");

        // create
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        System.out.println(sessionFactory);

        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        session.persist(student);
        tx.commit();
        session.close();

        // read

        Student student1 = session.get(Student.class, 1L);
        System.out.println(student1);

        //update

        Student student2 = session.get(Student.class, 1L);
        student2.setName("Anne frank 7");

        // delete

        Student student3 = session.get(Student.class, 1L);
        session.remove(student3);


    }
}
