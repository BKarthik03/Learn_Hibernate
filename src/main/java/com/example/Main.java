package com.example;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.setId(1);
        s1.setName("Ganesh");
        s1.setTech("Java");

        SessionFactory factory = new Configuration().addAnnotatedClass(Student.class).configure().buildSessionFactory();

        Session session = factory.openSession();

        Transaction transaction = session.beginTransaction();
        session.merge(s1);
        transaction.commit();

        session.close();
        factory.close();


    }
}
