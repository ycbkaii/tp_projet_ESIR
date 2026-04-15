package tpEsir.tables;

import jakarta.persistence.*;

@Entity
@Table(name = "Ecoute")
public class Ecoute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ecoute")
    private int id;

    @ManyToOne( fetch = FetchType.LAZY )
    @JoinColumn( name = "id_utilisateur" )
    private Utilisateur utilisateur;

    @ManyToOne( fetch = FetchType.LAZY )
    @JoinColumn( name = "id_morceau" )
    private Morceau morceau;

    public void setUtilisateur(Utilisateur u) {
        utilisateur = u;
    }


    public void setMorceaux(Morceau m) {
        morceau = m;
    }
}
