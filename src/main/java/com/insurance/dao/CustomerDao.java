package com.insurance.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import com.insurance.entity.Customer;
import com.insurance.entity.Policy;
import com.insurance.util.Hutil;


public class CustomerDao {
	
	public void registerCustomer(Customer customer) {
		
		EntityManagerFactory emf=Hutil.getEntityManagerFactory();
		EntityManager em=emf.createEntityManager();
		EntityTransaction tr=em.getTransaction();
		tr.begin();
		em.persist(customer);
		tr.commit();
		em.close();
	}	

}