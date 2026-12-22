
package com.cinebook.repository;

import com.cinebook.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import com.cinebook.entity.UserRole;
import java.util.List;
import java.util.Optional;

public interface UserRepository
        extends JpaRepository<User, Long> {

    Optional<User> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);

    List<User> findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
            String fullName,
            String email
    );

    List<User> findByActive(boolean active);

    long countByActive(boolean active);

    long countByRole(UserRole role);

}
