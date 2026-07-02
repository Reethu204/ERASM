package com.erasm.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.erasm.dto.request.ResourceRequestDto;
import com.erasm.dto.response.ResourceRequestResponse;
import com.erasm.entity.Project;
import com.erasm.entity.ResourceRequest;
import com.erasm.exception.ResourceNotFoundException;
import com.erasm.repository.ProjectRepository;
import com.erasm.repository.ResourceRequestRepository;
import com.erasm.service.AuditLogService;
import com.erasm.service.ResourceRequestService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ResourceRequestServiceImpl implements ResourceRequestService {

    private final ResourceRequestRepository resourceRequestRepository;
    private final ProjectRepository projectRepository;
    private final AuditLogService auditLogService;
    private static final Logger logger =
            LoggerFactory.getLogger(ResourceRequestServiceImpl.class);
    public ResourceRequestServiceImpl(
            ResourceRequestRepository resourceRequestRepository,
            ProjectRepository projectRepository,
            AuditLogService auditLogService) {

        this.resourceRequestRepository = resourceRequestRepository;
        this.projectRepository = projectRepository;
        this.auditLogService = auditLogService;
    }
    @Override
    public ResourceRequestResponse addResourceRequest(ResourceRequestDto request) {
    	logger.info("Creating resource request for project ID: {}",
    	        request.getProjectId());
        Project project = projectRepository.findById(request.getProjectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Project not found."));

        ResourceRequest resourceRequest = new ResourceRequest();

        resourceRequest.setProject(project);
        resourceRequest.setRequiredSkill(request.getRequiredSkill());
        resourceRequest.setRequiredCount(request.getRequiredCount());
        resourceRequest.setMinimumExperience(request.getMinimumExperience());
        resourceRequest.setRequestStatus(request.getRequestStatus());

        resourceRequest = resourceRequestRepository.save(resourceRequest);
        auditLogService.saveLog(
                "Resource Request Added",
                project.getProjectName());

        ResourceRequestResponse response = new ResourceRequestResponse();

        response.setRequestId(resourceRequest.getRequestId());
        response.setProjectName(project.getProjectName());
        response.setRequiredSkill(resourceRequest.getRequiredSkill());
        response.setRequiredCount(resourceRequest.getRequiredCount());
        response.setMinimumExperience(resourceRequest.getMinimumExperience());
        response.setRequestStatus(resourceRequest.getRequestStatus());
        logger.info("Resource request created successfully.");
        return response;
    }

    @Override
    public ResourceRequestResponse updateResourceRequest(
            Long requestId,
            ResourceRequestDto request) {
    	logger.info("Updating resource request ID: {}", requestId);
        ResourceRequest resourceRequest = resourceRequestRepository.findById(requestId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Resource Request not found."));

        Project project = projectRepository.findById(request.getProjectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Project not found."));

        resourceRequest.setProject(project);
        resourceRequest.setRequiredSkill(request.getRequiredSkill());
        resourceRequest.setRequiredCount(request.getRequiredCount());
        resourceRequest.setMinimumExperience(request.getMinimumExperience());
        resourceRequest.setRequestStatus(request.getRequestStatus());

        resourceRequest = resourceRequestRepository.save(resourceRequest);
        auditLogService.saveLog(
                "Resource Request Updated",
                project.getProjectName());

        ResourceRequestResponse response = new ResourceRequestResponse();

        response.setRequestId(resourceRequest.getRequestId());
        response.setProjectName(project.getProjectName());
        response.setRequiredSkill(resourceRequest.getRequiredSkill());
        response.setRequiredCount(resourceRequest.getRequiredCount());
        response.setMinimumExperience(resourceRequest.getMinimumExperience());
        response.setRequestStatus(resourceRequest.getRequestStatus());
        logger.info("Resource request updated successfully.");
        return response;
    }

    @Override
    public void deleteResourceRequest(Long requestId) {
    	logger.info("Deleting resource request ID: {}", requestId);
        ResourceRequest resourceRequest = resourceRequestRepository.findById(requestId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Resource Request not found."));
        auditLogService.saveLog(
                "Resource Request Deleted",
                resourceRequest.getProject().getProjectName());
        resourceRequestRepository.delete(resourceRequest);
        logger.info("Resource request deleted successfully.");
    }
    @Override
    public ResourceRequestResponse approveRequest(Long requestId) {
    	logger.info("Approving resource request ID: {}", requestId);
        ResourceRequest resourceRequest =
                resourceRequestRepository.findById(requestId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Resource Request not found."));

        resourceRequest.setRequestStatus("APPROVED");

        resourceRequest = resourceRequestRepository.save(resourceRequest);

        auditLogService.saveLog(
                "Resource Request Approved",
                resourceRequest.getProject().getProjectName());
        logger.info("Resource request approved successfully.");
        return mapToResponse(resourceRequest);
    }

    @Override
    public ResourceRequestResponse rejectRequest(Long requestId) {
    	logger.info("Rejecting resource request ID: {}", requestId);
        ResourceRequest resourceRequest =
                resourceRequestRepository.findById(requestId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Resource Request not found."));

        resourceRequest.setRequestStatus("REJECTED");

        resourceRequest = resourceRequestRepository.save(resourceRequest);

        auditLogService.saveLog(
                "Resource Request Rejected",
                resourceRequest.getProject().getProjectName());
        logger.info("Resource request rejected successfully.");
        return mapToResponse(resourceRequest);
    }
    @Override
    public ResourceRequestResponse getResourceRequest(Long requestId) {
    	logger.info("Fetching resource request ID: {}", requestId);
        ResourceRequest resourceRequest = resourceRequestRepository.findById(requestId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Resource Request not found."));

        ResourceRequestResponse response = new ResourceRequestResponse();

        response.setRequestId(resourceRequest.getRequestId());
        response.setProjectName(resourceRequest.getProject().getProjectName());
        response.setRequiredSkill(resourceRequest.getRequiredSkill());
        response.setRequiredCount(resourceRequest.getRequiredCount());
        response.setMinimumExperience(resourceRequest.getMinimumExperience());
        response.setRequestStatus(resourceRequest.getRequestStatus());
        logger.info("Resource request fetched successfully.");
        return response;
    }

    @Override
    public List<ResourceRequestResponse> getAllResourceRequests() {
    	logger.info("Fetching all resource requests.");
        return resourceRequestRepository.findAll()
                .stream()
                .map(resourceRequest -> {

                    ResourceRequestResponse response = new ResourceRequestResponse();

                    response.setRequestId(resourceRequest.getRequestId());
                    response.setProjectName(resourceRequest.getProject().getProjectName());
                    response.setRequiredSkill(resourceRequest.getRequiredSkill());
                    response.setRequiredCount(resourceRequest.getRequiredCount());
                    response.setMinimumExperience(resourceRequest.getMinimumExperience());
                    response.setRequestStatus(resourceRequest.getRequestStatus());
                    logger.info("All resource requests fetched successfully.");
                    return response;

                }).collect(Collectors.toList());
    }
    private ResourceRequestResponse mapToResponse(ResourceRequest resourceRequest) {

        ResourceRequestResponse response =
                new ResourceRequestResponse();

        response.setRequestId(resourceRequest.getRequestId());
        response.setProjectName(resourceRequest.getProject().getProjectName());
        response.setRequiredSkill(resourceRequest.getRequiredSkill());
        response.setRequiredCount(resourceRequest.getRequiredCount());
        response.setMinimumExperience(resourceRequest.getMinimumExperience());
        response.setRequestStatus(resourceRequest.getRequestStatus());

        return response;
    }
}
