package com.erasm.serviceimpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasm.dto.request.ResourceRequestDto;
import com.erasm.dto.response.ResourceRequestResponse;
import com.erasm.entity.Project;
import com.erasm.entity.ResourceRequest;
import com.erasm.exception.ResourceNotFoundException;
import com.erasm.repository.ProjectRepository;
import com.erasm.repository.ResourceRequestRepository;
import com.erasm.service.AuditLogService;

@ExtendWith(MockitoExtension.class)
class ResourceRequestServiceImplTest {

    @Mock
    private ResourceRequestRepository resourceRequestRepository;

    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private AuditLogService auditLogService;

    @InjectMocks
    private ResourceRequestServiceImpl resourceRequestService;

    @Test
    void addResourceRequest_ShouldAddSuccessfully() {

        ResourceRequestDto dto = new ResourceRequestDto();
        dto.setProjectId(1L);
        dto.setRequiredSkill("Java");
        dto.setRequiredCount(5);
        dto.setMinimumExperience(3);
        dto.setRequestStatus("PENDING");

        Project project = new Project();
        project.setProjectId(1L);
        project.setProjectName("ERASM");

        when(projectRepository.findById(1L))
                .thenReturn(Optional.of(project));

        when(resourceRequestRepository.save(any(ResourceRequest.class)))
                .thenAnswer(i -> i.getArgument(0));

        ResourceRequestResponse response =
                resourceRequestService.addResourceRequest(dto);

        assertNotNull(response);

        verify(resourceRequestRepository).save(any(ResourceRequest.class));
        verify(auditLogService).saveLog(anyString(), anyString());
    }

    @Test
    void approveRequest_ShouldApprove() {

        Project project = new Project();
        project.setProjectName("ERASM");

        ResourceRequest request = new ResourceRequest();
        request.setProject(project);
        request.setRequestStatus("PENDING");

        when(resourceRequestRepository.findById(1L))
                .thenReturn(Optional.of(request));

        when(resourceRequestRepository.save(any(ResourceRequest.class)))
                .thenAnswer(i -> i.getArgument(0));

        ResourceRequestResponse response =
                resourceRequestService.approveRequest(1L);

        assertEquals("APPROVED", response.getRequestStatus());
    }

    @Test
    void rejectRequest_ShouldReject() {

        Project project = new Project();
        project.setProjectName("ERASM");

        ResourceRequest request = new ResourceRequest();
        request.setProject(project);
        request.setRequestStatus("PENDING");

        when(resourceRequestRepository.findById(1L))
                .thenReturn(Optional.of(request));

        when(resourceRequestRepository.save(any(ResourceRequest.class)))
                .thenAnswer(i -> i.getArgument(0));

        ResourceRequestResponse response =
                resourceRequestService.rejectRequest(1L);

        assertEquals("REJECTED", response.getRequestStatus());
    }

    @Test
    void getAllResourceRequests_ShouldReturnList() {

        Project project = new Project();
        project.setProjectName("ERASM");

        ResourceRequest request = new ResourceRequest();
        request.setProject(project);
        request.setRequiredSkill("Java");

        when(resourceRequestRepository.findAll())
                .thenReturn(List.of(request));

        List<ResourceRequestResponse> list =
                resourceRequestService.getAllResourceRequests();

        assertEquals(1, list.size());
    }

    @Test
    void deleteResourceRequest_ShouldDelete() {

        Project project = new Project();
        project.setProjectName("ERASM");

        ResourceRequest request = new ResourceRequest();
        request.setProject(project);

        when(resourceRequestRepository.findById(1L))
                .thenReturn(Optional.of(request));

        resourceRequestService.deleteResourceRequest(1L);

        verify(resourceRequestRepository).delete(request);
    }

    @Test
    void addResourceRequest_ProjectNotFound() {

        ResourceRequestDto dto = new ResourceRequestDto();
        dto.setProjectId(1L);

        when(projectRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> resourceRequestService.addResourceRequest(dto));
    }

    @Test
    void approveRequest_NotFound() {

        when(resourceRequestRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> resourceRequestService.approveRequest(1L));
    }

    @Test
    void getResourceRequest_NotFound() {

        when(resourceRequestRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> resourceRequestService.getResourceRequest(1L));
    }

}