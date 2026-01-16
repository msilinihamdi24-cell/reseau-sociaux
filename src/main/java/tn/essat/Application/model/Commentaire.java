package tn.essat.Application.model;

import javax.persistence.*;

@Entity
public class Commentaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String texte;
    @ManyToOne
    private Utilisateur utilisateur;

    @ManyToOne
    private Publication publication;

    public Commentaire(Integer id, String texte, Utilisateur utilisateur, Publication publication) {
        this.id = id;
        this.texte = texte;
        this.utilisateur = utilisateur;
        this.publication = publication;
    }
    public Commentaire(){}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTexte() {
        return texte;
    }

    public void setTexte(String texte) {
        this.texte = texte;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public Publication getPublication() {
        return publication;
    }

    public void setPublication(Publication publication) {
        this.publication = publication;
    }
}
