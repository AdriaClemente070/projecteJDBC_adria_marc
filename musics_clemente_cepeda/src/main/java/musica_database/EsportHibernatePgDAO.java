package musica_database;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class EsportHibernatePgDAO{
    private final SessionFactory sessionFactory;

    public EsportHibernatePgDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public boolean add(Esport esport) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.save(esport);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
                return false;
            }
            throw e;
        }
        //throw new UnsupportedOperationException("Unimplemented method 'add'");
    }
    
    public List<Esport> getAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Esport", Esport.class).getResultList();
        }
    }
    public boolean userExists(String name) {
        return false;
    }

    public List<Esport> getAllChosen(int item) {
        throw new UnsupportedOperationException("Funcio nomes per a Atletes");
    }

}
