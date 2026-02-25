package org.jsp.onetoonebi;

import java.util.Scanner;

import javax.persistence.*;

public class FindUserByAadharId {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter AadharCard Id");
	int uid=sc.nextInt();
	EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
	EntityManager man=fac.createEntityManager();
	Query q=man.createQuery("select a.user from AadharCard a where a.id=?1");
	q.setParameter(1, uid);
	try {
		User u=(User) q.getSingleResult();
		System.out.println(u);
	} catch (NoResultException e) {
		System.err.println("No User Info Found since AadharCard Id is Invalid");
	}
}
}
