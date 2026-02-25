package com.feecollection.service;

import com.feecollection.dto.ReceiptResponse;
import com.feecollection.model.FeeCollection;
import com.feecollection.model.Receipt;
import com.feecollection.repository.FeeCollectionRepository;
import com.feecollection.repository.ReceiptRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReceiptService {

    @Autowired
    private ReceiptRepository receiptRepository;

    @Autowired
    private FeeCollectionRepository feeCollectionRepository;

    public ReceiptResponse generateReceipt(Long feeCollectionId, String grade, String mobileNumber) {
        FeeCollection feeCollection = feeCollectionRepository.findById(feeCollectionId)
                .orElseThrow(() -> new IllegalArgumentException("Fee collection not found with id: " + feeCollectionId));

        Receipt receipt = new Receipt();
        receipt.setFeeCollection(feeCollection);
        receipt.setReceiptNumber(feeCollection.getReceiptNumber());
        receipt.setStudentId(feeCollection.getStudentId());
        receipt.setStudentName(feeCollection.getStudentName());
        receipt.setSchoolName(feeCollection.getSchoolName());
        receipt.setGrade(grade);
        receipt.setMobileNumber(mobileNumber);
        receipt.setFeeAmount(feeCollection.getFeeAmount());
        receipt.setFeeType(feeCollection.getFeeType());
        receipt.setPaymentMethod(feeCollection.getPaymentMethod());
        receipt.setTransactionDate(feeCollection.getTransactionDate());
        receipt.setRemarks(feeCollection.getRemarks());

        Receipt saved = receiptRepository.save(receipt);
        return ReceiptResponse.from(saved);
    }

    public ReceiptResponse getReceipt(Long id) {
        Receipt receipt = receiptRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Receipt not found with id: " + id));
        return ReceiptResponse.from(receipt);
    }

    public ReceiptResponse getReceiptByReceiptNumber(String receiptNumber) {
        Receipt receipt = receiptRepository.findByReceiptNumber(receiptNumber)
                .orElseThrow(() -> new IllegalArgumentException("Receipt not found with number: " + receiptNumber));
        return ReceiptResponse.from(receipt);
    }

    public List<ReceiptResponse> getReceiptsByStudentId(Long studentId) {
        return receiptRepository.findByStudentId(studentId)
                .stream()
                .map(ReceiptResponse::from)
                .collect(Collectors.toList());
    }

    public List<ReceiptResponse> getAllReceipts() {
        return receiptRepository.findAll()
                .stream()
                .map(ReceiptResponse::from)
                .collect(Collectors.toList());
    }
}