package tn.essat.Application.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.essat.Application.model.Publication;

public interface IPublication extends JpaRepository<Publication,Integer> {
}
