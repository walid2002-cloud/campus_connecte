package sid.org.eventservice.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

@FeignClient(name = "club-service")
public interface ClubRestClient {

    @GetMapping("/clubs/{id}")
    Map<String, Object> getClubById(@PathVariable Long id);
}
