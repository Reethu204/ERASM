package com.erasm.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.request.ResourceRequestDto;
import com.erasm.dto.response.ResourceRequestResponse;
import com.erasm.service.ResourceRequestService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/resource-requests")
public class ResourceRequestController {

    private final ResourceRequestService resourceRequestService;

    public ResourceRequestController(ResourceRequestService resourceRequestService) {
        this.resourceRequestService = resourceRequestService;
    }
    @PreAuthorize("hasRole('MANAGER')")
    @PostMapping
    public ResponseEntity<ResourceRequestResponse> addResourceRequest(
           @Valid @RequestBody ResourceRequestDto request) {

        ResourceRequestResponse response =
                resourceRequestService.addResourceRequest(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    @PreAuthorize("hasRole('MANAGER')")
    @PutMapping("/{id}")
    public ResponseEntity<ResourceRequestResponse> updateResourceRequest(
            @PathVariable Long id,
            @Valid @RequestBody ResourceRequestDto request) {

        return ResponseEntity.ok(
                resourceRequestService.updateResourceRequest(id, request));
    }
    @PreAuthorize("hasRole('MANAGER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteResourceRequest(
            @PathVariable Long id) {

        resourceRequestService.deleteResourceRequest(id);
        return ResponseEntity.ok("Resource Request deleted successfully.");
    }
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @GetMapping("/{id}")
    public ResponseEntity<ResourceRequestResponse> getResourceRequest(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                resourceRequestService.getResourceRequest(id));
    }
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @GetMapping
    public ResponseEntity<List<ResourceRequestResponse>> getAllResourceRequests() {

        return ResponseEntity.ok(
                resourceRequestService.getAllResourceRequests());
    }
    @PreAuthorize("hasRole('MANAGER')")
    @PutMapping("/{id}/approve")
    public ResponseEntity<ResourceRequestResponse> approveRequest(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                resourceRequestService.approveRequest(id));
    }
    @PreAuthorize("hasRole('MANAGER')")
    @PutMapping("/{id}/reject")
    public ResponseEntity<ResourceRequestResponse> rejectRequest(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                resourceRequestService.rejectRequest(id));
    }
}
