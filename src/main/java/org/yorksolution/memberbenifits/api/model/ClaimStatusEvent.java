package org.yorksolution.memberbenifits.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@Entity
@Table(name = "claim_lines")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClaimStatusEvent {
    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "claim_id", nullable = false)
    private Claim claim;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ClaimStatus status;

    @Column(name = "occured_at", nullable = false)
    private OffsetDateTime occuredAt;

    private String note;

    @PrePersist
    public void onCreate() {
        if (occuredAt == null) this.occuredAt = OffsetDateTime.now();
    }
}
