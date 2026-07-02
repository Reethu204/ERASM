package com.erasm.serviceimpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import java.math.BigDecimal;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.erasm.dto.request.ProjectRequest;
import com.erasm.dto.response.ProjectResponse;
import com.erasm.entity.Project;
import com.erasm.exception.DuplicateResourceException;
import com.erasm.exception.ResourceNotFoundException;
import com.erasm.repository.ProjectRepository;
import com.erasm.service.AuditLogService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProjectServiceImplTest {

    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private AuditLogService auditLogService;

    @InjectMocks
    private ProjectServiceImpl projectService;

    @Test
    void addProject_ShouldAddProjectSuccessfully() {

        ProjectRequest request = new ProjectRequest();

        request.setProjectName("ERASM");
        request.setClientName("ABC");
        request.setTechnologyStack("Spring Boot");
        request.setBudget(new BigDecimal("100000"));
        request.setStartDate(LocalDate.now());
        request.setEndDate(LocalDate.now().plusMonths(6));
        request.setStatus("ACTIVE");

        when(projectRepository.existsByProjectName("ERASM"))
                .thenReturn(false);

        ProjectResponse response = projectService.addProject(request);

        assertNotNull(response);

        verify(projectRepository).save(any(Project.class));
        verify(auditLogService).saveLog(anyString(), anyString());
    }

    @Test
    void getProject_ShouldReturnProject() {

        Project project = new Project();

        project.setProjectId(1L);
        project.setProjectName("ERASM");

        when(projectRepository.findById(1L))
                .thenReturn(Optional.of(project));

        ProjectResponse response = projectService.getProject(1L);

        assertEquals("ERASM", response.getProjectName());
    }

    @Test
    void getAllProjects_ShouldReturnList() {

        Project project = new Project();

        project.setProjectName("ERASM");

        when(projectRepository.findAll())
                .thenReturn(List.of(project));

        List<ProjectResponse> list =
                projectService.getAllProjects();

        assertEquals(1, list.size());
    }

    @Test
    void deleteProject_ShouldDeleteProject() {

        Project project = new Project();

        project.setProjectName("ERASM");

        when(projectRepository.findById(1L))
                .thenReturn(Optional.of(project));

        projectService.deleteProject(1L);

        verify(projectRepository).delete(project);
    }

    @Test
    void addProject_ShouldThrowDuplicateException() {

        ProjectRequest request = new ProjectRequest();

        request.setProjectName("ERASM");

        when(projectRepository.existsByProjectName("ERASM"))
                .thenReturn(true);

        assertThrows(
                DuplicateResourceException.class,
                () -> projectService.addProject(request)
        );
    }

    @Test
    void getProject_ShouldThrowNotFoundException() {

        when(projectRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> projectService.getProject(1L)
        );
    }

}