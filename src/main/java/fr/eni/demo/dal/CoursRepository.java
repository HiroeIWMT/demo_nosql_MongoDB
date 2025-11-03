package fr.eni.demo.dal;

import fr.eni.demo.bo.clefcomposite.Cours;
import fr.eni.demo.bo.clefcomposite.CoursId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CoursRepository extends MongoRepository<Cours, CoursId> {
}
