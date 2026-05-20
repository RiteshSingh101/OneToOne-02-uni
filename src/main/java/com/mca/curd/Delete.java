package com.mca.curd;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.mca.entity.Person;

public class Delete {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("rit");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Person p1 = em.find(Person.class, 3);
		
		if(p1 != null) {
			et.begin();
			em.remove(p1);
			et.commit();
			
			System.out.println("Record Deleted....");
		} else {
			System.out.println("Not Deleted...");
		}
	}
}
