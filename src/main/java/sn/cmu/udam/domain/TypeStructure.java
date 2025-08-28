package sn.cmu.udam.domain;

import javax.persistence.*;

@Entity
@Table(name = "type_structure")
public class TypeStructure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;
    private String libelle;

    @Column(name = "categorie_id")
    private Long categorieId;

    // Getters & Setters
}