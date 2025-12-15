package sid.org.userservice.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Map;

@FeignClient(name = "EVENT-SERVICE")
public interface EventRestClient {

    @GetMapping("/events/club/{clubId}")
    List<Map<String, Object>> getEventsByClub(
            @PathVariable("clubId") Long clubId
    );
}
