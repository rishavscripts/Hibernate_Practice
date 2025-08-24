package com.rishavscript;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class Main {
    public static void main(String[] args) {
//        Student s1 = new Student();
//        s1.setSname("Abir Mukherjee");
//        s1.setSid(3);
//        s1.setSage(19);
        //System.out.println(s1);

        // Creating the Configuration.
        Configuration cfg = new Configuration();
        cfg.addAnnotatedClass(com.rishavscript.Student.class);
        cfg.configure();

        // Creating the Session_Factory.
        SessionFactory sf = cfg.buildSessionFactory();

        // Creating a session.
        Session session = sf.openSession();

//        Transaction transaction = session.beginTransaction();
//        //Saving the object into the database.
//        session.persist(s1);
//        transaction.commit();
//
//        Fetching data from the database.
//        Student s2 = session.find(Student.class, 1);
//        System.out.println(s2);

//        Updating data
//        Student s3 = new Student();
//        s3.setSname("Rishav");
//        s3.setSid(1);
//        s3.setSage(21);
//        Transaction transaction = session.beginTransaction();
//        session.merge(s3);
//        transaction.commit();
//
//       Deleting data. (fetch +delete)
//        Student s2 = session.find(Student.class,1); // fetching the data
//        session.remove(s2);

        // Fetching Data other than Primary Key. Here HQL comes into play.
        // HQL means Hibernate Query Language.
        // Query in SQL -> "Select * from student."/ " Select * from student where sage = 20."
        // Query in HQL -> "From student"/"From student where sage = 20"
        int age = 21;
        Query query = session.createQuery("FROM Student WHERE sage = ?1");
        query.setParameter(1,age);  // it maps to the ?1 field.
        // thats how we can fetch data by external variable through HQL.
        List<Student> students = query.getResultList();
        System.out.println(students);


        session.close();
        sf.close();
    // Testing branch
    }
}
