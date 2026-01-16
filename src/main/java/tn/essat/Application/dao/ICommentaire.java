package tn.essat.Application.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.essat.Application.model.Commentaire;

@Repository
public interface ICommentaire extends JpaRepository<Commentaire,Integer> {
}
