package sid.org.clubservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import sid.org.clubservice.entities.Club;

@RepositoryRestResource
public interface ClubRepository extends JpaRepository<Club, Long> {
}
