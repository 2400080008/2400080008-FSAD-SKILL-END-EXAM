package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {
        // Create SessionFactory
        SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();

        // Insert records using persistent object
        insertTickets(sessionFactory);

        // Update fields using HQL with positional parameters
        updateTicket(sessionFactory, 1, "Updated Name", "Confirmed");

        // Close SessionFactory
        sessionFactory.close();
    }

    private static void insertTickets(SessionFactory sessionFactory) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            // Create Ticket objects
            Ticket ticket1 = new Ticket("John Doe", new Date(), "Pending", 100.0);
            Ticket ticket2 = new Ticket("Jane Smith", new Date(), "Confirmed", 150.0);

            // Save tickets
            session.save(ticket1);
            session.save(ticket2);

            transaction.commit();
            System.out.println("Tickets inserted successfully.");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    private static void updateTicket(SessionFactory sessionFactory, int id, String newName, String newStatus) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            // HQL update query with positional parameters
            String hql = "UPDATE Ticket SET name = ?, status = ? WHERE id = ?";
            Query query = session.createQuery(hql);
            query.setParameter(0, newName);
            query.setParameter(1, newStatus);
            query.setParameter(2, id);

            int result = query.executeUpdate();
            transaction.commit();

            System.out.println("Updated " + result + " ticket(s).");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}