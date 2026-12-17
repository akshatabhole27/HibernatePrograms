package com.upgrad.MyFirstHibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.upgrad.MyFirstHibernate.entity.Employee;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Configuration cfg=new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	SessionFactory factory=cfg.buildSessionFactory();
    	
    	//System.out.println(factory.isClosed());
    	Session session=factory.openSession();
    	Transaction tx=session.beginTransaction();
    	
    	Employee e1 = new Employee("Bob",850.0);
    	Employee e2 = new Employee("Chris",1100.0);
    	Employee e3 = new Employee("David",900.0);
    	
    	session.save(e1);
    	session.save(e2);
    	session.save(e3);
    	
    	
    	tx.commit();
    	session.close();


    }
}
