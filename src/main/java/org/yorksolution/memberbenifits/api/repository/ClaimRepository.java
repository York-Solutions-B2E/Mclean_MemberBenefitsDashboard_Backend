package org.yorksolution.memberbenifits.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.yorksolution.memberbenifits.api.model.Claim;

import java.util.UUID;

public interface ClaimRepository extends JpaRepository<Claim, UUID> {
}
