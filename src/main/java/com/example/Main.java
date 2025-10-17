package com.example;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setId(4);
        s1.setName("Alien4");
        s1.setTech("Java");

//        Configuration config =  new  Configuration();
//        config.addAnnotatedClass(Student.class);
//        config.configure("hibernate.cfg.xml");
//above three lines are within same line below
        SessionFactory factory = new Configuration()
                                .addAnnotatedClass(Student.class)
                                .configure()
                                .buildSessionFactory();

        Session session = factory.openSession();


        Transaction tx = session.beginTransaction();
        session.persist(s1);
        tx.commit();

        session.close();
        factory.close();


    }
}
