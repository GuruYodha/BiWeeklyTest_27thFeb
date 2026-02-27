package com.insurance.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import com.insurance.entity.Policy;
import com.insurance.util.Hutil;

public class PolicyDao {

	
	public List<Policy> viewPolicies() {
		
		EntityManagerFactory emf=Hutil.getEntityManagerFactory();
		EntityManager em=emf.createEntityManager();

        Query query = em.createQuery("from ");
        List<Policy> list = query.getResultList();

        em.close();

        return list;
		
		
	}
	public void purchasePolicy(int id) {

		EntityManagerFactory emf=Hutil.getEntityManagerFactory();
		EntityManager em=emf.createEntityManager();
		EntityTransaction tr=em.getTransaction();
		
		Policy p=em.find(Policy.class, id);
		
		if (p != null) {
		   System.out.println("Policy purchased "+ p);
		 }
}
}
