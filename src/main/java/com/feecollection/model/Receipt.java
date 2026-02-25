package com.feecollection.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "receipts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Receipt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "fee_collection_id", referencedColumnName = "id")
    private FeeCollection feeCollection;

    @Column(nullable = false, unique = true)
    private String receiptNumber;

    @Column(nullable = false)
    private Long studentId;

    @Column(nullable = false)
    private String studentName;

    @Column(nullable = false)
    private String schoolName;

    @Column(nullable = false)
    private String grade;

    @Column(nullable = false)
    private String mobileNumber;

    @Column(nullable = false)
    private BigDecimal feeAmount;

    @Column(nullable = false)
    private String feeType;

    @Column(nullable = false)
    private String paymentMethod;

    @Column(nullable = false)
    private Long issueDate = System.currentTimeMillis();

    @Column(nullable = false)
    private Long transactionDate;

    @Column(length = 500)
    private String remarks;

    @Column(nullable = false)
    private String status = "ISSUED"; // ISSUED, CANCELLED
}