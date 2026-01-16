package tn.essat.Application.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.essat.Application.dao.IPublication;
import tn.essat.Application.dao.IUser;
import tn.essat.Application.model.Publication;
import tn.essat.Application.model.Utilisateur;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/publication")
public class PublicationController {
    @Autowired
    IPublication dao;
    @Autowired
    private IUser iUser;
    @GetMapping("/publications")
    public List<Publication> f1() {
        return dao.findAll();
    }
    @GetMapping("/publications/{id}")
    public Publication f2(@PathVariable int id) {
        return dao.findById(id).get();

    }
    @PostMapping("/addpubl")
    public Publication addPublication(@RequestBody Publication p) {
        // Récupérer l'utilisateur créateur depuis la base
        Utilisateur creator = iUser.findById(p.getUsercreate().getId())
                .orElseThrow(() -> new RuntimeException("Utilisateur créateur introuvable"));
        p.setUsercreate(creator);

        // Récupérer l'utilisateur lecteur si fourni
        if (p.getUserread() != null && p.getUserread().getId() != null) {
            Utilisateur reader = iUser.findById(p.getUserread().getId())
                    .orElseThrow(() -> new RuntimeException("Utilisateur lecteur introuvable"));
            p.setUserread(reader);
        } else {
            p.setUserread(null);
        }

        // Sauvegarder la publication
        return dao.save(p);
    }

    @DeleteMapping("/del/{id}")
    public void f4(@PathVariable ("id") int id)
    { dao.deleteById(id); }


}
