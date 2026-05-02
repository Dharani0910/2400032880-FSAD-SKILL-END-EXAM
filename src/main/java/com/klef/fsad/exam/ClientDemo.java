package com.klef.fsad.exam;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;
import java.util.Scanner;

public class ClientDemo {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
			Session session = HibernateUtil.getSessionFactory().openSession();
			Transaction tx = null;

			try {
			    tx = session.beginTransaction();

			    System.out.println("Enter Hospital Name:");
			    String name = sc.nextLine();

			    System.out.println("Enter Description:");
			    String desc = sc.nextLine();

			    System.out.println("Enter Status:");
			    String status = sc.nextLine();

			    Hospital h = new Hospital(name, desc, new Date(), status);
			    session.save(h);

			    tx.commit();
			    System.out.println("Inserted ID: " + h.getId());

			    System.out.println("Enter ID to fetch:");
			    int id = sc.nextInt();

			    Hospital fetched = session.get(Hospital.class, id);

			    if (fetched != null) {
			        System.out.println("Name: " + fetched.getName());
			        System.out.println("Description: " + fetched.getDescription());
			        System.out.println("Status: " + fetched.getStatus());
			    } else {
			        System.out.println("Not found");
			    }

			} catch (Exception e) {
			    if (tx != null) tx.rollback();
			    e.printStackTrace();
			} finally {
			    session.close();
			}
		} catch (HibernateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
}
