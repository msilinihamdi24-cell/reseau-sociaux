package tn.essat.Application.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.essat.Application.model.Utilisateur;


@Repository 
public interface IUser extends JpaRepository <Utilisateur, Integer> {

	public 	Utilisateur findByUsername(String username);
	
}
