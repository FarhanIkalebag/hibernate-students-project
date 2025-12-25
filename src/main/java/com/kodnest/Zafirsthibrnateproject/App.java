package com.kodnest.Zafirsthibrnateproject;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
        System.out.println("Enter Students name, marks, emails");
        Student s1 = new Student(sc.next(), sc.nextInt(), sc.next());
        
//        Hibernate 7 steps
        
//        step 1 = load the config file
        Configuration c = new Configuration();
        c.configure("hibernate.cfg.xml");
        
//        create a session factory
        SessionFactory factory   = c.buildSessionFactory();
//        open the sesion 
        Session session =  factory.openSession();
//        begin the transaction
        Transaction trans = session.beginTransaction();
//        operation perform (persist measn map the obj to db)
        session.persist(s1);
//        commit the trnsaction
        trans.commit();
//        close all the sesions
        session.close();
        factory.close();
        
        
    }
}
