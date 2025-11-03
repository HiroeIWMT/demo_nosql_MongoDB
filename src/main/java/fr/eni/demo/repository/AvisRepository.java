package fr.eni.demo.repository;

import fr.eni.demo.bo.Avis;
import fr.eni.demo.bo.Formateur;
import fr.eni.demo.bo.Stagiaire;
import fr.eni.demo.bo.clefcomposite.Cours;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AvisRepository extends MongoRepository<Avis, String> {

    List<Avis> findByNoteCours(@Param("noteCours") int noteCours);
    List<Avis> findByNoteCoursGreaterThan(@Param("noteCours") int noteCours);
    List<Avis> findByNoteCoursLessThan(@Param("noteCours") int noteCours);
    List<Avis> findByStagiaire(@Param("stagiaire") Stagiaire stagiaire);
    List<Avis> findByFormateur(@Param("f") Formateur f);
    List<Avis> findByCours(@Param("c") Cours c);
}
