package com.feecollection.service;

import com.feecollection.dto.FeeCollectionRequest;
import com.feecollection.dto.FeeCollectionResponse;
import com.feecollection.model.FeeCollection;
import com.feecollection.repository.FeeCollectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FeeCollectionService {

    @Autowired
    private FeeCollectionRepository feeCollectionRepository;

    public FeeCollectionResponse collectFee(FeeCollectionRequest request) {
        String receiptNumber = generateReceiptNumber();
        
        FeeCollection feeCollection = new FeeCollection();
        feeCollection.setStudentId(request.getStudentId());
        feeCollection.setStudentName(request.getStudentName());
        feeCollection.setSchoolName(request.getSchoolName());
        feeCollection.setFeeAmount(request.getFeeAmount());
        feeCollection.setFeeType(request.getFeeType());
        feeCollection.setPaymentMethod(request.getPaymentMethod());
        feeCollection.setReceiptNumber(receiptNumber);
        feeCollection.setRemarks(request.getRemarks());

        FeeCollection saved = feeCollectionRepository.save(feeCollection);
        return FeeCollectionResponse.from(saved);
    }

    public FeeCollectionResponse getFeeCollection(Long id) {
        FeeCollection feeCollection = feeCollectionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Fee collection not found with id: " + id));
        return FeeCollectionResponse.from(feeCollection);
    }

    public List<FeeCollectionResponse> getFeeCollectionsByStudentId(Long studentId) {
        return feeCollectionRepository.findByStudentId(studentId)
                .stream()
                .map(FeeCollectionResponse::from)
                .collect(Collectors.toList());
    }

    public List<FeeCollectionResponse> getAllFeeCollections() {
        return feeCollectionRepository.findAll()
                .stream()
                .map(FeeCollectionResponse::from)
                .collect(Collectors.toList());
    }

    private String generateReceiptNumber() {
        return "RCP-" + System.currentTimeMillis();
    }
}