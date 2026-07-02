package com.erasm.service;

import java.util.List;

import com.erasm.dto.request.ResourceRequestDto;
import com.erasm.dto.response.ResourceRequestResponse;

public interface ResourceRequestService {

    ResourceRequestResponse addResourceRequest(ResourceRequestDto request);

    ResourceRequestResponse updateResourceRequest(
            Long requestId,
            ResourceRequestDto request);

    void deleteResourceRequest(Long requestId);

    ResourceRequestResponse getResourceRequest(Long requestId);

    List<ResourceRequestResponse> getAllResourceRequests();

   
    ResourceRequestResponse approveRequest(Long requestId);

    ResourceRequestResponse rejectRequest(Long requestId);
}