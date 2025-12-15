package sid.org.userservice;

import sid.org.userservice.entities.User;
import sid.org.userservice.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInit {

    @Bean
    CommandLineRunner initUsers(UserRepository repo, PasswordEncoder encoder) {
        return args -> {

            repo.save(User.builder()
                    .username("walid")
                    .email("walid@emsi.ma")
                    .password(encoder.encode("1234")) // ✅ ENCODÉ
                    .role("USER")
                    .clubId(2L)
                    .build());

            repo.save(User.builder()
                    .username("amine")
                    .email("amine@emsi.ma")
                    .password(encoder.encode("1234")) // ✅ ENCODÉ
                    .role("USER")
                    .clubId(3L)
                    .build());
        };
    }
}
