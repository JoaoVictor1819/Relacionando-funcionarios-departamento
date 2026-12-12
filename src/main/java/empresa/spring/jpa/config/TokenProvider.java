package empresa.spring.jpa.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class TokenProvider {

    @Value("${jwt.exporation}")
    private Long expirationTime;

    @Value("${jwt.key}")
    private String key;
}
