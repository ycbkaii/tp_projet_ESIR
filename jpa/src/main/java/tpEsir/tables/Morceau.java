package tpEsir.tables;

import jakarta.persistence.*;

@Entity
@Table(name = "morceau")
public class Morceau {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_morceau")
    private int id;

    @Column(nullable = false)
    private String nom;
}
