package empresa.spring.jpa.entity.Roles;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;

@Entity
@Table(name = "roles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class RolesEntity implements GrantedAuthority {

    @Id
    private Long Id;
    private String nome;

    @Override
    public @Nullable String getAuthority() {
        return nome;
    }
}
