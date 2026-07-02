package com.erasm.service;

import java.util.List;

import com.erasm.dto.request.AllocationRequest;
import com.erasm.dto.response.AllocationResponse;

public interface AllocationService {

    AllocationResponse allocateEmployee(
            AllocationRequest request);

    AllocationResponse updateAllocation(
            Long allocationId,
            AllocationRequest request);

    void deleteAllocation(Long allocationId);

    AllocationResponse getAllocation(Long allocationId);

    List<AllocationResponse> getAllAllocations();
    AllocationResponse reallocateEmployee(
            Long allocationId,
            AllocationRequest request);

    void releaseAllocation(Long allocationId);


}