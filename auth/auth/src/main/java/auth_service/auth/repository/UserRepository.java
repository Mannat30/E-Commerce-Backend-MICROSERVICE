package auth_service.auth.repository;

import auth_service.auth.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository
        extends JpaRepository<UserEntity,Long>{

    Optional<UserEntity>
    findByEmail(String email);

}