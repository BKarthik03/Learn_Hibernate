package com.example;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

//        Configuration config =  new  Configuration();
//        config.addAnnotatedClass(Student.class);
//        config.configure("hibernate.cfg.xml");
//above three lines are within same line below
        SessionFactory factory = new Configuration().addAnnotatedClass(Student.class).configure().buildSessionFactory();

        Session session = factory.openSession();
        //load -> Eager fetching
//        Student s1 = session.byId(Student.class).load(4);

        //get ->Eager fetching
//          Student s1 = session.get(Student.class,4);

        //getReference ->Lazy Fetching
//        Student s1 = session.byId(Student.class).getReference(4);

        //find -> Eager Fetching
        Student s1 = session.find(Student.class, 4);
        System.out.println(s1);

        session.close();
        factory.close();


    }
}
