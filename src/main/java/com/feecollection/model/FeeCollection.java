package com.feecollection.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "fee_collections")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeeCollection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Student ID is required")
    @Column(nullable = false)
    private Long studentId;

    @NotBlank(message = "Student name is required")
    @Column(nullable = false)
    private String studentName;

    @NotBlank(message = "School name is required")
    @Column(nullable = false)
    private String schoolName;

    @NotNull(message = "Fee amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Fee amount must be greater than 0")
    @Column(nullable = false)
    private BigDecimal feeAmount;

    @NotBlank(message = "Fee type is required")
    @Column(nullable = false)
    private String feeType; // e.g., "Tuition", "Lab", "Library", "Sports"

    @NotBlank(message = "Payment method is required")
    @Column(nullable = false)
    private String paymentMethod; // e.g., "Cash", "Card", "Check", "Online Transfer"

    @Column(nullable = false)
    private String receiptNumber;

    @Column(nullable = false)
    private Long transactionDate = System.currentTimeMillis();

    @Column(nullable = false, updatable = false)
    private Long createdAt = System.currentTimeMillis();

    @Column(nullable = false)
    private Long updatedAt = System.currentTimeMillis();

    @Column(length = 500)
    private String remarks;
}