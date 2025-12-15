package sid.org.eventservice.config;

import sid.org.eventservice.entities.Event;
import sid.org.eventservice.repository.EventRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInit {

    @Bean
    CommandLineRunner initEvents(EventRepository repo) {
        return args -> {
            repo.save(Event.builder()
                    .title("Hackathon EMSI")
                    .description("Compétition IT")
                    .date("2025-01-10")
                    .clubId(2L)
                    .build());

            repo.save(Event.builder()
                    .title("Conférence AI")
                    .description("IA & Data")
                    .date("2025-02-15")
                    .clubId(2L)
                    .build());
        };
    }
}
