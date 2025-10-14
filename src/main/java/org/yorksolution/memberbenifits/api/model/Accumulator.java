package org.yorksolution.memberbenifits.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Entity
@Table(name = "accumulators")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Accumulator {
    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "enrollment_id", nullable = false)
    private Enrollment enrollment;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccumulatorType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NetworkTier tier;

    @Column(name = "limit_amount", nullable = false)
    private BigDecimal limitAmount;

    @Column(name = "used_amount", nullable = false)
    private BigDecimal usedAmount;
}
