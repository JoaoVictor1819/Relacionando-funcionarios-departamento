package empresa.spring.jpa.repository;

import empresa.spring.jpa.entity.Roles.RolesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RolesRepository extends JpaRepository<RolesEntity, Long> {
    Optional<RolesEntity> findByNome(String nome);

}
