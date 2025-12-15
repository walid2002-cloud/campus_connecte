package sid.org.eventservice.repository;

import sid.org.eventservice.entities.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findByClubId(Long clubId);
}
