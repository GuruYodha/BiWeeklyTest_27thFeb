package com.insurance.util;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Hutil {
	private static EntityManagerFactory emf=Persistence.createEntityManagerFactory("soumik");
	
	public static EntityManagerFactory getEntityManagerFactory() {
		return emf;
	}
}
