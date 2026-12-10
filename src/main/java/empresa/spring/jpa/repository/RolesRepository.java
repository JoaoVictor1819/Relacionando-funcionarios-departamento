package empresa.spring.jpa.repository;

import empresa.spring.jpa.entity.Roles.RolesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolesRepository extends JpaRepository<RolesEntity, Long> {
}
