package spring.tparchitectureetudiants.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import spring.tparchitectureetudiants.model.Etudiant;

import java.util.List;

@RepositoryRestResource
public interface EtudiantRepository extends JpaRepository<Etudiant,Long> {

    List<Etudiant> findByNom(@Param("nom") String nom);
}
