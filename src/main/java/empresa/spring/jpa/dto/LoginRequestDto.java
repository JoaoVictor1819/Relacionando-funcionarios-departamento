package empresa.spring.jpa.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class LoginRequestDto {


    @NotBlank
    public String email;

    @NotBlank
    public String senha;

}
