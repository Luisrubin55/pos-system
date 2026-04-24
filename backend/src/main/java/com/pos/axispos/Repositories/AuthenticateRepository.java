package com.pos.axispos.Repositories;

import com.pos.axispos.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthenticateRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);
    Optional<User> findByToken(String token);

    Boolean existsByEmail(String email);

    Boolean existsByToken(String token);
}
