package org.yorksolution.memberbenifits.api.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.yorksolution.memberbenifits.api.model.ClaimLine;

import java.util.UUID;

public interface ClaimLineRepository extends JpaRepository<ClaimLine, UUID> {
}
