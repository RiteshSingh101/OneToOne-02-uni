package com.mca.curd;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.mca.entity.Person;

public class Update {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("rit");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Person p1 = em.find(Person.class, 1);
		
		if(p1 != null) {
			System.out.println("---Person---");
			p1.setName("Ritesh");
			p1.setAge(24);
			
			et.begin();
			em.merge(p1);
			et.commit();
			
			System.out.println("Record Updated...");
		} else {
			System.out.println("Not Found");
		}
	}
}
