package fr.eni.demo.repository;

import fr.eni.demo.bo.Avis;
import fr.eni.demo.bo.Formateur;
import fr.eni.demo.bo.Stagiaire;
import fr.eni.demo.bo.clefcomposite.Cours;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(collectionResourceRel = "avis", path="avis")
public interface AvisRepository extends MongoRepository<Avis, String> {

    List<Avis> findByNoteCours(@Param("noteCours") int noteCours);

    List<Avis> findByNoteCoursGreaterThan(@Param("noteCours") int noteCours);

    List<Avis> findByNoteCoursLessThan(@Param("noteCours") int noteCours);

    //List<Avis> findByStagiaire(@Param("stagiaire") Stagiaire stagiaire);
    List<Avis> findByStagiaireImmatriculation(@Param("immatriculation") Stagiaire immatriculation);

    //List<Avis> findByFormateur(@Param("f") Formateur f);
    List<Avis> findByFormateurEmail(@Param("email") String email);

    //List<Avis> findByCours(@Param("c") Cours c);
    List<Avis> findByCoursReference(@Param("reference") String reference);
}
