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
@Table(name = "claim_lines")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClaimLine {
    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "claim_id", nullable = false)
    private Claim claim;

    @Column(name = "line_number", nullable = false)
    private Integer lineNumber;

    @Column(name = "cpt_code", nullable = false)
    private String cptCode;

    @Column(nullable = false)
    private String description;

    @Column(name = "billed_amount", nullable = false)
    private BigDecimal billedAmount;

    @Column(name = "allowed_amount", nullable = false)
    private BigDecimal allowedAmount;

    @Column(name = "deductible_applied", nullable = false)
    private BigDecimal deductibleApplied;

    @Column(name = "copay_applied", nullable = false)
    private BigDecimal copayApplied;

    @Column(name = "coinsurance_applied", nullable = false)
    private BigDecimal coinsuranceApplied;

    @Column(name = "plan_paid", nullable = false)
    private BigDecimal planPaid;

    @Column(name = "member_responsibility", nullable = false)
    private BigDecimal memberResponsibility;

}
