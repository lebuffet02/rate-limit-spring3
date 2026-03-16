package api.rate.limit;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class ApiTestController {

    @GetMapping
    @RateLimiter(name = "api-test", fallbackMethod = "customFallback")
    public String testRateLimit() {
        return "You have access to this endpoint.";
    }

    public String customFallback(Exception ex) {
        return "API Test is unavailable at the moment. Please try again later." + ex.getMessage();
    }
}