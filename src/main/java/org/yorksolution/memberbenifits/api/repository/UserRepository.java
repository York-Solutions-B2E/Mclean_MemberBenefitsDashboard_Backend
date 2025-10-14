package org.yorksolution.memberbenifits.api.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.yorksolution.memberbenifits.api.model.User;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByAuthProviderAndAuthSub(String authProvider, String authSub);
    Optional<User> findByEmail(String email);
}
