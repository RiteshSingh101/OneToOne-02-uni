package com.mca.curd;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.mca.entity.PanCard;
import com.mca.entity.Person;

public class Save {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("rit");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Person p1 = new Person();
		p1.setPid(3);
		p1.setName("Ritek Saud");
		p1.setAge(22);
		p1.setGen('M');
		
		
		PanCard pan = new PanCard();
		pan.setPanid(103);
		pan.setAdd("Kalyan");
		
		p1.setPancard(pan);
		
		et.begin();
		em.persist(p1);
		em.persist(pan);
		et.commit();
		
		System.out.println("Saved...");
	}
}
