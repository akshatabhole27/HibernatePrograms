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
public class AppForGet 
{
    public static void main( String[] args )
    {
    	Configuration cfg=new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	SessionFactory factory=cfg.buildSessionFactory();
    	
    	//System.out.println(factory.isClosed());
    	Session session=factory.openSession();
    	
    		Employee emp1 = session.get(Employee.class, 5);
    	System.out.println(emp1);
    	
    	System.out.println("Hiiii!!");
    	Employee emp2 = session.get(Employee.class, 5);
    	System.out.println(emp2);
    	
    	Employee emp3 = session.get(Employee.class, 5);
    	
    	System.out.println(emp3.getEname());
    
		
    	
    	session.close();


    }
}
