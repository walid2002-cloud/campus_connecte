package sid.org.eventservice.controller;

import sid.org.eventservice.entities.Event;
import sid.org.eventservice.feign.ClubRestClient;
import sid.org.eventservice.repository.EventRepository;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventRepository eventRepository;
    private final ClubRestClient clubRestClient;

    public EventController(EventRepository eventRepository,
                           ClubRestClient clubRestClient) {
        this.eventRepository = eventRepository;
        this.clubRestClient = clubRestClient;
    }

    // ======================
    // GET ALL EVENTS
    // ======================
    @GetMapping
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    // ======================
    // GET EVENT + CLUB (Feign)
    // ======================
    @GetMapping("/{id}")
    public Map<String, Object> getEvent(@PathVariable Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        Map<String, Object> club = clubRestClient.getClubById(event.getClubId());

        Map<String, Object> response = new HashMap<>();
        response.put("event", event);
        response.put("club", club);

        return response;
    }

    // ======================
    // GET EVENTS BY CLUB
    // ======================
    @GetMapping("/club/{clubId}")
    public List<Event> getEventsByClub(@PathVariable Long clubId) {
        return eventRepository.findByClubId(clubId);
    }

    // ======================
    // CREATE EVENT (POST)
    // ======================
    @PostMapping
    public Event createEvent(@RequestBody Event event) {

        // Vérifier que le club existe (via Feign)
        clubRestClient.getClubById(event.getClubId());

        return eventRepository.save(event);
    }

    // ======================
    // DELETE EVENT (optionnel mais pro)
    // ======================
    @DeleteMapping("/{id}")
    public void deleteEvent(@PathVariable Long id) {
        eventRepository.deleteById(id);
    }
}
