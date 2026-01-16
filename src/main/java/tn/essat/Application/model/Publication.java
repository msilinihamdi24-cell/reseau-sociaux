package tn.essat.Application.model;

import javax.persistence.*;

@Entity

public class Publication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String contenu;
    private int likes = 0;

    @ManyToOne
    @JoinColumn(name = "usercreate_id")
    private Utilisateur usercreate;

    @ManyToOne
    @JoinColumn(name = "userread_id")
    private Utilisateur userread;

    public Publication(int id, String contenu, int likes, Utilisateur usercreate, Utilisateur userread) {
        this.id = id;
        this.contenu = contenu;
        this.likes = likes;
        this.usercreate = usercreate;
        this.userread = userread;
    }
    public Publication(){}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getContenu() {
        return contenu;
    }

    public void setContenu(String contenu) {
        this.contenu = contenu;
    }

    public int getLikes() {
        return likes;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    public Utilisateur getUsercreate() {
        return usercreate;
    }

    public void setUsercreate(Utilisateur usercreate) {
        this.usercreate = usercreate;
    }

    public Utilisateur getUserread() {
        return userread;
    }

    public void setUserread(Utilisateur userread) {
        this.userread = userread;
    }
}
