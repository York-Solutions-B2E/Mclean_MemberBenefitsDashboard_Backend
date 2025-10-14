package org.yorksolution.memberbenifits.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.yorksolution.memberbenifits.api.model.Document;

import java.util.UUID;

public interface DocumentRepository extends JpaRepository<Document, UUID> {
}
