package com.erasm.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

import com.erasm.dto.request.ProjectRequest;
import com.erasm.dto.response.ProjectResponse;
import com.erasm.entity.Project;
import com.erasm.exception.DuplicateResourceException;
import com.erasm.exception.ResourceNotFoundException;
import com.erasm.repository.ProjectRepository;
import com.erasm.service.ProjectService;
import com.erasm.service.AuditLogService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ProjectServiceImpl implements ProjectService {

	private final ProjectRepository projectRepository;
	private final AuditLogService auditLogService;
	private static final Logger logger =
	        LoggerFactory.getLogger(ProjectServiceImpl.class);

	public ProjectServiceImpl(ProjectRepository projectRepository, AuditLogService auditLogService) {

		this.projectRepository = projectRepository;
		this.auditLogService = auditLogService;
	}

	@Override
	public ProjectResponse addProject(ProjectRequest request) {
		logger.info("Adding project: {}", request.getProjectName());
		logger.warn("Project already exists: {}", request.getProjectName());
		if (projectRepository.existsByProjectName(request.getProjectName())) {
			throw new DuplicateResourceException("Project already exists.");
		}

		Project project = new Project();

		project.setProjectName(request.getProjectName());
		project.setClientName(request.getClientName());
		project.setTechnologyStack(request.getTechnologyStack());
		project.setBudget(request.getBudget());
		project.setStartDate(request.getStartDate());
		project.setEndDate(request.getEndDate());
		project.setStatus(request.getStatus());

		project = projectRepository.save(project);
		auditLogService.saveLog(
		        "Project Added",
		        project.getProjectName());

		ProjectResponse response = new ProjectResponse();

		response.setProjectId(project.getProjectId());
		response.setProjectName(project.getProjectName());
		response.setClientName(project.getClientName());
		response.setTechnologyStack(project.getTechnologyStack());
		response.setBudget(project.getBudget());
		response.setStartDate(project.getStartDate());
		response.setEndDate(project.getEndDate());
		response.setStatus(project.getStatus());
		logger.info("Project added successfully.");
		return response;
	}

	@Override
	public ProjectResponse updateProject(Long projectId, ProjectRequest request) {
		logger.info("Updating project ID: {}", projectId);
		Project project = projectRepository.findById(projectId)
				.orElseThrow(() -> new ResourceNotFoundException("Project not found."));

		project.setProjectName(request.getProjectName());
		project.setClientName(request.getClientName());
		project.setTechnologyStack(request.getTechnologyStack());
		project.setBudget(request.getBudget());
		project.setStartDate(request.getStartDate());
		project.setEndDate(request.getEndDate());
		project.setStatus(request.getStatus());

		project = projectRepository.save(project);
		auditLogService.saveLog(
		        "Project Updated",
		        project.getProjectName());

		ProjectResponse response = new ProjectResponse();

		response.setProjectId(project.getProjectId());
		response.setProjectName(project.getProjectName());
		response.setClientName(project.getClientName());
		response.setTechnologyStack(project.getTechnologyStack());
		response.setBudget(project.getBudget());
		response.setStartDate(project.getStartDate());
		response.setEndDate(project.getEndDate());
		response.setStatus(project.getStatus());
		logger.info("Project updated successfully.");
		return response;
	}

	@Override
	public void deleteProject(Long projectId) {
		logger.info("Deleting project ID: {}", projectId);
		Project project = projectRepository.findById(projectId)
				.orElseThrow(() -> new ResourceNotFoundException("Project not found."));
		auditLogService.saveLog(
		        "Project Deleted",
		        project.getProjectName());
		projectRepository.delete(project);
		logger.info("Project deleted successfully.");
	}

	@Override
	public List<ProjectResponse> getAllProjects() {
		logger.info("Fetching all projects.");
		return projectRepository.findAll().stream().map(project -> {

			ProjectResponse response = new ProjectResponse();

			response.setProjectId(project.getProjectId());
			response.setProjectName(project.getProjectName());
			response.setClientName(project.getClientName());
			response.setTechnologyStack(project.getTechnologyStack());
			response.setBudget(project.getBudget());
			response.setStartDate(project.getStartDate());
			response.setEndDate(project.getEndDate());
			response.setStatus(project.getStatus());
			logger.info("Projects fetched successfully.");
			return response;
		}).collect(Collectors.toList());
	}

	@Override
	public ProjectResponse getProject(Long projectId) {
		logger.info("Fetching project ID: {}", projectId);
		Project project = projectRepository.findById(projectId)
				.orElseThrow(() -> new ResourceNotFoundException("Project not found."));

		ProjectResponse response = new ProjectResponse();

		response.setProjectId(project.getProjectId());
		response.setProjectName(project.getProjectName());
		response.setClientName(project.getClientName());
		response.setTechnologyStack(project.getTechnologyStack());
		response.setBudget(project.getBudget());
		response.setStartDate(project.getStartDate());
		response.setEndDate(project.getEndDate());
		response.setStatus(project.getStatus());
		logger.info("Project fetched successfully.");
		return response;
	}
}
//Project module completed