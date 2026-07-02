package com.erasm.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.request.AllocationRequest;
import com.erasm.dto.response.AllocationResponse;
import com.erasm.service.AllocationService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/allocations")
public class AllocationController {

    private final AllocationService allocationService;

    public AllocationController(AllocationService allocationService) {
        this.allocationService = allocationService;
    }
    @PreAuthorize("hasRole('MANAGER')")
    @PostMapping
    public ResponseEntity<AllocationResponse> allocateEmployee(
           @Valid @RequestBody AllocationRequest request) {

        return new ResponseEntity<>(
                allocationService.allocateEmployee(request),
                HttpStatus.CREATED);
    }
    @PreAuthorize("hasRole('MANAGER')")
    @PutMapping("/{id}")
    public ResponseEntity<AllocationResponse> updateAllocation(
            @PathVariable Long id,
            @Valid @RequestBody AllocationRequest request) {

        return ResponseEntity.ok(
                allocationService.updateAllocation(id, request));
    }
    @PreAuthorize("hasRole('MANAGER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAllocation(
            @PathVariable Long id) {

        allocationService.deleteAllocation(id);

        return ResponseEntity.ok("Allocation deleted successfully.");
    }
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @GetMapping("/{id}")
    public ResponseEntity<AllocationResponse> getAllocation(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                allocationService.getAllocation(id));
    }
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @GetMapping
    public ResponseEntity<List<AllocationResponse>> getAllAllocations() {

        return ResponseEntity.ok(
                allocationService.getAllAllocations());
    }
    @PreAuthorize("hasRole('MANAGER')")
    @PutMapping("/reallocate/{id}")
    public ResponseEntity<AllocationResponse> reallocateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody AllocationRequest request) {

        return ResponseEntity.ok(
                allocationService.reallocateEmployee(id, request));
    }
    @PreAuthorize("hasRole('MANAGER')")
    @PutMapping("/release/{id}")
    public ResponseEntity<String> releaseAllocation(
            @PathVariable Long id) {

        allocationService.releaseAllocation(id);

        return ResponseEntity.ok(
                "Allocation released successfully.");
    }
}
