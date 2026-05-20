package com.mca.curd;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.mca.entity.PanCard;
import com.mca.entity.Person;

public class Fetch {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("rit");
		EntityManager em = emf.createEntityManager();
		
		
		Person p1 = em.find(Person.class, 1);
		
		if(p1 != null) {
			System.out.println("---Person---");
			System.out.println(p1.getPid());
			System.out.println(p1.getName());
			System.out.println(p1.getAge());
			System.out.println(p1.getGen());
			
			PanCard pan = p1.getPancard();
			System.out.println("---PanCard---");
			System.out.println(pan.getPanid());
			System.out.println(pan.getAdd());
		}
	}
}
