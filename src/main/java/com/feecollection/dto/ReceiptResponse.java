package com.feecollection.dto;

import com.feecollection.model.Receipt;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReceiptResponse {

    private Long id;
    private String receiptNumber;
    private Long studentId;
    private String studentName;
    private String schoolName;
    private String grade;
    private String mobileNumber;
    private BigDecimal feeAmount;
    private String feeType;
    private String paymentMethod;
    private Long issueDate;
    private Long transactionDate;
    private String remarks;
    private String status;

    public static ReceiptResponse from(Receipt receipt) {
        return ReceiptResponse.builder()
                .id(receipt.getId())
                .receiptNumber(receipt.getReceiptNumber())
                .studentId(receipt.getStudentId())
                .studentName(receipt.getStudentName())
                .schoolName(receipt.getSchoolName())
                .grade(receipt.getGrade())
                .mobileNumber(receipt.getMobileNumber())
                .feeAmount(receipt.getFeeAmount())
                .feeType(receipt.getFeeType())
                .paymentMethod(receipt.getPaymentMethod())
                .issueDate(receipt.getIssueDate())
                .transactionDate(receipt.getTransactionDate())
                .remarks(receipt.getRemarks())
                .status(receipt.getStatus())
                .build();
    }
}