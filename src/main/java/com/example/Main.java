package com.example;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {


        SessionFactory factory = new Configuration().addAnnotatedClass(Student.class).configure().buildSessionFactory();

        Session session = factory.openSession();

        Transaction transaction = session.beginTransaction();
        Student s1 = session.find(Student.class, 4);
        session.remove(s1);
        transaction.commit();


        session.close();
        factory.close();


    }
}
