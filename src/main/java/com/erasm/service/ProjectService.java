package com.erasm.service;

import java.util.List;

import com.erasm.dto.request.ProjectRequest;
import com.erasm.dto.response.ProjectResponse;

public interface ProjectService {

    ProjectResponse addProject(ProjectRequest request);

    ProjectResponse updateProject(Long projectId,
                                  ProjectRequest request);

    void deleteProject(Long projectId);

    ProjectResponse getProject(Long projectId);

    List<ProjectResponse> getAllProjects();


}