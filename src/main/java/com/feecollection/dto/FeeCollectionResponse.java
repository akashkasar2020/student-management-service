package com.feecollection.dto;

import com.feecollection.model.FeeCollection;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeeCollectionResponse {

    private Long id;
    private Long studentId;
    private String studentName;
    private String schoolName;
    private BigDecimal feeAmount;
    private String feeType;
    private String paymentMethod;
    private String receiptNumber;
    private Long transactionDate;
    private Long createdAt;
    private String remarks;

    public static FeeCollectionResponse from(FeeCollection feeCollection) {
        return FeeCollectionResponse.builder()
                .id(feeCollection.getId())
                .studentId(feeCollection.getStudentId())
                .studentName(feeCollection.getStudentName())
                .schoolName(feeCollection.getSchoolName())
                .feeAmount(feeCollection.getFeeAmount())
                .feeType(feeCollection.getFeeType())
                .paymentMethod(feeCollection.getPaymentMethod())
                .receiptNumber(feeCollection.getReceiptNumber())
                .transactionDate(feeCollection.getTransactionDate())
                .createdAt(feeCollection.getCreatedAt())
                .remarks(feeCollection.getRemarks())
                .build();
    }
}