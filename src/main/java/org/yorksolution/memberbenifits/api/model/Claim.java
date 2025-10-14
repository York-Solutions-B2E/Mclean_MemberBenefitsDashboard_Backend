package org.yorksolution.memberbenifits.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@Entity
@Table(name = "claims")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Claim {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String claimNumber;

    @ManyToOne
    @JoinColumn(name ="member_id", nullable = false)
    private Member member;

    @ManyToOne
    @JoinColumn(name ="provider_id", nullable = false)
    private Provider provider;

    @Column(name = "service_start_date", nullable = false)
    private LocalDate serviceStartDate;

    @Column(name = "service_end_date", nullable = false)
    private LocalDate serviceEndDate;

    @Column(name = "received_date", nullable = false)
    private LocalDate receivedDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ClaimStatus status;

    @Column(name = "total_billed", nullable = false)
    private BigDecimal totalBilled;

    @Column(name = "total_allowed", nullable = false)
    private BigDecimal totalAllowed;

    @Column(name = "total_plan_paid", nullable = false)
    private BigDecimal totalPlanPaid;

    @Column(name = "total_member_responsibility", nullable = false)
    private BigDecimal totalMemberResponsibility;

    @OneToMany(mappedBy = "claim", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<ClaimLine> lines = new ArrayList<>();

    @OneToMany(mappedBy = "claim", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<ClaimStatusEvent> statusHistory = new ArrayList<>();

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        updatedAt = OffsetDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = OffsetDateTime.now();
    }

    // Helper method to add a claim line
    public void addClaimLine(ClaimLine claimLine) {
        claimLine.setClaim(this);
        lines.add(claimLine);
    }

    // Helper method to add a status event
    public void addStatusEvent(ClaimStatusEvent statusEvent) {
        statusEvent.setClaim(this);
        statusHistory.add(statusEvent);
    }

    // Helper method to calculate totals from line items
    public void calculateTotals() {
        if (lines != null && !lines.isEmpty()) {
            this.totalBilled = lines.stream()
                    .map(ClaimLine::getBilledAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            this.totalAllowed = lines.stream()
                    .map(ClaimLine::getAllowedAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            this.totalPlanPaid = lines.stream()
                    .map(ClaimLine::getPlanPaid)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            this.totalMemberResponsibility = lines.stream()
                    .map(ClaimLine::getMemberResponsibility)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        }
    }

    // Helper method to get current status
    public ClaimStatusEvent getCurrentStatusEvent() {
        if (statusHistory != null && !statusHistory.isEmpty()) {
            return statusHistory.get(statusHistory.size() - 1); // Last event
        }
        return null;
    }
}
