package com.DMS.Project.Entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Needy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // =========================
    // USER RELATION
    // =========================
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // =========================
    // PERSONAL VERIFICATION
    // =========================
    @Column(nullable = false)
    private String fullName;

    private LocalDate dateOfBirth;

    @Column(nullable = false, unique = true)
    private String governmentIdNumber;   // Aadhar / PAN

    private String idProofFile;          // uploaded ID proof file

    @Pattern(regexp = "^$|^[0-9]{10}$",
        message = "Mobile number must be 10 digits")
    private String mobileNumber;

    // =========================
    // REQUEST DETAILS
    // =========================
    @Column(nullable = false)
    private String title;

    @Column(length = 500, nullable = false)
    private String description;

    @Column(nullable = false)
    private String category;  // MEDICAL, EDUCATION, etc.

    @Min(1)
    @Column(nullable = false)
    private Double amountRequired;

    private LocalDate deadlineDate;

    private String supportingDocument;   // Medical bill, fee receipt etc.

    // =========================
    // FINANCIAL INFO
    // =========================
    private Double monthlyIncome;

    private String employmentStatus;

    private Integer familyMembers;

    // =========================
    // PAYMENT DETAILS
    // =========================
    private String upiID;
    private String upiHolderName;

    private String accountHolderName;
    private String bankName;

    @Pattern(
    regexp = "^$|^[0-9]{9,18}$",
    message = "Account number must be 9-18 digits"
    )
    private String accountNumber;

    @Pattern(
    regexp = "^$|^[A-Z]{4}0[A-Z0-9]{6}$",
    message = "Invalid IFSC code"
    )
    private String ifscCode;

    // =========================
    // ADMIN VERIFICATION
    // =========================
    @Enumerated(EnumType.STRING)
    private NeedyStatus status = NeedyStatus.PENDING;

    @Column(length = 500)
    private String adminRemark;

    // =========================
    // AUDIT FIELDS
    // =========================
    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.status = NeedyStatus.PENDING;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
