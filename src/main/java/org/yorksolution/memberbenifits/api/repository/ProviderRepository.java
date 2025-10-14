package org.yorksolution.memberbenifits.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.yorksolution.memberbenifits.api.model.Accumulator;

import java.util.UUID;

public interface ProviderRepository extends JpaRepository<Accumulator, UUID> {
}
