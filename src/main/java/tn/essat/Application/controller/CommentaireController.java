package tn.essat.Application.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.essat.Application.dao.ICommentaire;
import tn.essat.Application.dao.IPublication;
import tn.essat.Application.dao.IUser;
import tn.essat.Application.model.Commentaire;
import tn.essat.Application.model.Publication;
import tn.essat.Application.model.Utilisateur;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/cmntr")
public class CommentaireController {
    @Autowired
    ICommentaire dao;
    @Autowired
    private IUser iUser;
    @Autowired
    IPublication dao_p;
    @GetMapping("/cmntrs")
    public List<Commentaire> f1() {
        return dao.findAll();
    }
    @PostMapping("/add")
    public Commentaire addCommentaire(@RequestBody Commentaire c) {
        // Vérifier et récupérer l'utilisateur
        Utilisateur user = iUser.findById(c.getUtilisateur().getId())
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
        c.setUtilisateur(user);

        // Vérifier et récupérer la publication
        Publication publ = dao_p.findById(c.getPublication().getId())
                .orElseThrow(() -> new RuntimeException("Publication introuvable"));
        c.setPublication(publ);

        // Sauvegarder le commentaire
        return dao.save(c);
    }




    @DeleteMapping("/del/{id}")
    public void f4(@PathVariable ("id") int id)
    { dao.deleteById(id); }
}
