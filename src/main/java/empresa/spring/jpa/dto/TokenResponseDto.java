package empresa.spring.jpa.dto;

public record TokenResponseDto(String token, long expirationTime) {
}
