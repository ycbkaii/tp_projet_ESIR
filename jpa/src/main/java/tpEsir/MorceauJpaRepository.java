package tpEsir;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import tpEsir.tables.Ecoute;
import tpEsir.tables.Morceau;
import tpEsir.tables.Utilisateur;

import java.util.List;

public class MorceauJpaRepository {
    public List<Morceau> findByArtiste(String nomArtiste) {
        try (    EntityManager em = ESIRifyPersistence.getEMF().createEntityManager ()) {
            return em.createQuery("SELECT id from Morceau m", Morceau.class).getResultList();
        }
    }

    // Enregistre une ecoute dans une transaction explicite
    public void enregistrerEcoute(Integer userId, Integer morceauld) {
        EntityManager em = ESIRifyPersistence.getEMF().
                createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Utilisateur u = em.find(Utilisateur.class, userId);
            Morceau m = em.find(Morceau.class, morceauld);
            Ecoute e = new Ecoute();
            e.setUtilisateur(u);
            e.setMorceaux(m);
            em.persist(e);
            tx.commit();
// Le trigger MySQL trg_increment_ecoutes s’execute cote serveur
// 1? objet ’m’ en memoire n’est PAS mis a jour automatiquement.
// 11 faut appeler em.refresh(m) pour recharger sa valeur depuis la base.
        } catch (Exception ex) {
            tx.rollback();
            throw ex;
        } finally {
            em.close();
        }
    }
}