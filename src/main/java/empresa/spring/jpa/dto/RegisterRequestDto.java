package empresa.spring.jpa.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class RegisterRequestDto {

    @NotBlank
    public String nome;

    @NotBlank
    public String email;

    @NotBlank
    public String senha;

}
