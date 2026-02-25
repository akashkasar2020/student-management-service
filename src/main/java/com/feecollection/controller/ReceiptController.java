package com.feecollection.controller;

import com.feecollection.dto.ReceiptResponse;
import com.feecollection.service.ReceiptService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/receipts")
@Tag(name = "Receipt Management", description = "APIs for managing receipts")
public class ReceiptController {

    @Autowired
    private ReceiptService receiptService;

    @PostMapping("/{feeCollectionId}")
    @Operation(summary = "Generate receipt", description = "Generate receipt for a fee collection")
    @ApiResponse(responseCode = "201", description = "Receipt generated successfully",
            content = @Content(schema = @Schema(implementation = ReceiptResponse.class)))
    @ApiResponse(responseCode = "404", description = "Fee collection not found")
    public ResponseEntity<ReceiptResponse> generateReceipt(
            @PathVariable Long feeCollectionId,
            @RequestParam String grade,
            @RequestParam String mobileNumber) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(receiptService.generateReceipt(feeCollectionId, grade, mobileNumber));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get receipt by ID", description = "Retrieve receipt details")
    @ApiResponse(responseCode = "200", description = "Receipt found",
            content = @Content(schema = @Schema(implementation = ReceiptResponse.class)))
    @ApiResponse(responseCode = "404", description = "Receipt not found")
    public ResponseEntity<ReceiptResponse> getReceipt(@PathVariable Long id) {
        return ResponseEntity.ok(receiptService.getReceipt(id));
    }

    @GetMapping("/receipt-number/{receiptNumber}")
    @Operation(summary = "Get receipt by receipt number", description = "Retrieve receipt by receipt number")
    @ApiResponse(responseCode = "200", description = "Receipt found",
            content = @Content(schema = @Schema(implementation = ReceiptResponse.class)))
    @ApiResponse(responseCode = "404", description = "Receipt not found")
    public ResponseEntity<ReceiptResponse> getReceiptByReceiptNumber(@PathVariable String receiptNumber) {
        return ResponseEntity.ok(receiptService.getReceiptByReceiptNumber(receiptNumber));
    }

    @GetMapping("/student/{studentId}")
    @Operation(summary = "Get receipts by student ID", description = "Retrieve all receipts for a student")
    @ApiResponse(responseCode = "200", description = "List of receipts")
    public ResponseEntity<List<ReceiptResponse>> getReceiptsByStudentId(@PathVariable Long studentId) {
        return ResponseEntity.ok(receiptService.getReceiptsByStudentId(studentId));
    }

    @GetMapping
    @Operation(summary = "Get all receipts", description = "Retrieve all receipt records")
    @ApiResponse(responseCode = "200", description = "List of all receipts")
    public ResponseEntity<List<ReceiptResponse>> getAllReceipts() {
        return ResponseEntity.ok(receiptService.getAllReceipts());
    }
}