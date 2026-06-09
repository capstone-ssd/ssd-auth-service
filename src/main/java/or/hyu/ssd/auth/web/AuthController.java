package or.hyu.ssd.auth.web;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/auth")
public class AuthController {

    @GetMapping("/info")
    public Map<String, Object> info() {
        return Map.of(
                "service", "ssd-auth-service",
                "status", "UP",
                "responsibility", "authentication");
    }
}
