package sid.org.userservice.repository;

import sid.org.userservice.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByClubId(Long clubId);

    Optional<User> findByUsername(String username);

    Optional<User> findByEmail(String email);
}
