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
		
	    EntityManagerFactory emf = Hutil.getEntityManagerFactory();
	    EntityManager em = emf.createEntityManager();
	    List<Policy> policies = null;

	    try {
	        policies = em.createQuery("FROM Policy", Policy.class).getResultList();
	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        em.close();
	    }
	    return policies;
	}
	
	public Policy purchasePolicy(int id) {

		EntityManagerFactory emf=Hutil.getEntityManagerFactory();
		EntityManager em=emf.createEntityManager();
		EntityTransaction tr=em.getTransaction();
		
		Policy p=em.find(Policy.class, id);
		
		if (p != null) {
		   return p;
		 }
		else return null;
	}
	
	public void addPolicy(Policy policy) {
		EntityManagerFactory emf=Hutil.getEntityManagerFactory();
		EntityManager em=emf.createEntityManager();
		EntityTransaction tr=em.getTransaction();
		tr.begin();
		em.persist(policy);
		tr.commit();
		em.close();
	}
}
