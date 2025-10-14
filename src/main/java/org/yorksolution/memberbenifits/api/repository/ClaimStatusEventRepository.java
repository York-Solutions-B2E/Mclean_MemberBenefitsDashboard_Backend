package org.yorksolution.memberbenifits.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.yorksolution.memberbenifits.api.model.ClaimStatusEvent;

import java.util.UUID;

public interface ClaimStatusEventRepository extends JpaRepository<ClaimStatusEvent, UUID> {
}
