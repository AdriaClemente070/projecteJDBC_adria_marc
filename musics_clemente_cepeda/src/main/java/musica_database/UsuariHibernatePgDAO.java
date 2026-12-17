package musica_database;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.mindrot.jbcrypt.BCrypt;

public class UsuariHibernatePgDAO{

    private final SessionFactory sessionFactory;

    public UsuariHibernatePgDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }
    
    public boolean login(String dni, String contra) {
        if (dni == null || contra == null) {
            return false;
        }

        try (Session session = sessionFactory.openSession()) {
            Usuari usuariDb = session.createQuery(
                    "FROM Usuari u WHERE u.dni = :dni", Usuari.class)
                    .setParameter("dni", dni)
                    .uniqueResult();

            if (usuariDb == null) {
                return false;
            }

            return BCrypt.checkpw(contra, usuariDb.getContra());
        } catch (Exception e) {
            System.out.println(e);
            return false;
        }
    }

    public boolean add(Usuari user) {
        if (userExists(user) == false){
            if (user.getContra().length() < 4){
                System.out.println("Contrasenya massa curta");
                return false;
            }else{ 
                String contraEncriptada = BCrypt.hashpw(user.getContra(), BCrypt.gensalt(12));
                user.setContra(contraEncriptada);

                Transaction transaction = null;
                
                try (Session session = sessionFactory.openSession()) {
                    transaction = session.beginTransaction();
                    session.save(user);
                    transaction.commit();
                    return true;
                } catch (Exception e) {
                    if (transaction != null) {
                        transaction.rollback();
                        return false;
                    }
                    throw e;
                }
            }
        }else{
            System.out.println("DNI ja existent");
            return false;
        }
        
    }
    
    public List<Usuari> getAll() {
       try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Usuari", Usuari.class).getResultList();
        }
    }

    public boolean userExists(Usuari user) {
        String dni = user.getContra();
        try (Session session = sessionFactory.openSession()) {
            Usuari usuariDb = session.createQuery(
                    "FROM Usuari u WHERE u.dni = :dni", Usuari.class)
                    .setParameter("dni", dni)
                    .uniqueResult();

            if (usuariDb == null) {
                return false;
            }else{
                return true;
            }
        }
    }
}
