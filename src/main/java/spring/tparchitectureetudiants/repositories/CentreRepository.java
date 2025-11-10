package spring.tparchitectureetudiants.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import spring.tparchitectureetudiants.model.Centre;

@RepositoryRestResource
public interface CentreRepository extends JpaRepository<Centre, Long> {
}
