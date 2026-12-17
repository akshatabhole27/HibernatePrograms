package com.upgrad.MyFirstHibernate;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.upgrad.MyFirstHibernate.entity.Employee;

/**
 * Hello world!
 *
 */
public class AppForLoad2 
{
    public static void main( String[] args )
    {
    	Configuration cfg=new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	SessionFactory factory=cfg.buildSessionFactory();
    	
    	//System.out.println(factory.isClosed());
    	Session session=factory.openSession();
    	
    	Employee emp1 = session.load(Employee.class, 5);
    	System.out.println("Hiii");
    	System.out.println(emp1.getEmpId());
    	System.out.println("Byeee");
    	System.out.println(emp1.getEname());
    	
    	Employee emp2 = session.load(Employee.class, 5);
    	System.out.println(emp2.getEname());
    	
    	session.close();


    }
}
