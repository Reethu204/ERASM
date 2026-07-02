package com.erasm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erasm.entity.ResourceRequest;

@Repository
public interface ResourceRequestRepository extends JpaRepository<ResourceRequest, Long> {

    List<ResourceRequest> findByProjectProjectId(Long projectId);

    List<ResourceRequest> findByRequestStatus(String requestStatus);

    List<ResourceRequest> findByRequestStatusIgnoreCase(String requestStatus);
}