package org.jsp.onetoonebi;

import javax.persistence.*;

public class SaveUserAndAadharCard {
 public static void main(String[] args) {
	EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
	EntityManager man=fac.createEntityManager();
	EntityTransaction tran=man.getTransaction();
	tran.begin();
	
	User u=new User();
	u.setName("Chinal");
	u.setPhone(6371285654L);
	
	AadharCard card=new AadharCard();
	card.setNumber(811488893129L);
	card.setAdress("Odisha");
	card.setUser(u);
	u.setCard(card);
	man.persist(u);
	tran.commit();
}
}
