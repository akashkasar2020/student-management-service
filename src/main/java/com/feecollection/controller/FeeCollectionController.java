package com.feecollection.controller;

import com.feecollection.dto.FeeCollectionRequest;
import com.feecollection.dto.FeeCollectionResponse;
import com.feecollection.service.FeeCollectionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fee-collections")
@Tag(name = "Fee Collection", description = "APIs for managing fee collections")
public class FeeCollectionController {

    @Autowired
    private FeeCollectionService feeCollectionService;

    @PostMapping
    @Operation(summary = "Collect student fee", description = "Record a new fee collection")
    @ApiResponse(responseCode = "201", description = "Fee collected successfully",
            content = @Content(schema = @Schema(implementation = FeeCollectionResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid input")
    public ResponseEntity<FeeCollectionResponse> collectFee(@Valid @RequestBody FeeCollectionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(feeCollectionService.collectFee(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get fee collection by ID", description = "Retrieve fee collection details")
    @ApiResponse(responseCode = "200", description = "Fee collection found",
            content = @Content(schema = @Schema(implementation = FeeCollectionResponse.class)))
    @ApiResponse(responseCode = "404", description = "Fee collection not found")
    public ResponseEntity<FeeCollectionResponse> getFeeCollection(@PathVariable Long id) {
        return ResponseEntity.ok(feeCollectionService.getFeeCollection(id));
    }

    @GetMapping("/student/{studentId}")
    @Operation(summary = "Get fee collections by student ID", description = "Retrieve all fee collections for a student")
    @ApiResponse(responseCode = "200", description = "List of fee collections")
    public ResponseEntity<List<FeeCollectionResponse>> getFeeCollectionsByStudentId(@PathVariable Long studentId) {
        return ResponseEntity.ok(feeCollectionService.getFeeCollectionsByStudentId(studentId));
    }

    @GetMapping
    @Operation(summary = "Get all fee collections", description = "Retrieve all fee collection records")
    @ApiResponse(responseCode = "200", description = "List of all fee collections")
    public ResponseEntity<List<FeeCollectionResponse>> getAllFeeCollections() {
        return ResponseEntity.ok(feeCollectionService.getAllFeeCollections());
    }
}