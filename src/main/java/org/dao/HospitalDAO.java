package org.dao;

import org.models.Pacient;
import org.models.Sectie;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class HospitalDAO {

    public HospitalDAO() {
    }

    public List<Sectie> getAllSectie() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Sectie", Sectie.class).list();
        }
    }

    public void addSectie(Sectie s) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(s);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;
        }
    }

    public void deleteSectie(int idSectie) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Sectie s = session.get(Sectie.class, idSectie);
            if (s != null) {
                session.remove(s);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;
        }
    }


    public List<Pacient> getAllPacient(int idSectie) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "from Pacient p where p.sectie.id = :sectieId";
            return session.createQuery(hql, Pacient.class).setParameter("sectieId", idSectie).list();
        }
    }

    public List<Pacient> getAllPacientiFaraWhere() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Pacient", Pacient.class).list();
        }
    }

    public void addPacient(Pacient p) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(p);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;
        }
    }

    public void updatePacient(Pacient p) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(p);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;
        }
    }

    public void deletePacient(int idPacient) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Pacient p = session.get(Pacient.class, idPacient);
            if (p != null) {
                session.remove(p);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;
        }
    }
}