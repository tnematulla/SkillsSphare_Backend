package com.SkillsSphare.service.impl;

import com.SkillsSphare.dao.ProjectDao;
import com.SkillsSphare.dto.ProjectRequest;
import com.SkillsSphare.dto.ProjectResponse;
import com.SkillsSphare.exception.ResourceNotFoundException;
import com.SkillsSphare.mapper.ProjectMapper;
import com.SkillsSphare.model.Project;
import com.SkillsSphare.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectDao projectDao;
    private final ProjectMapper projectMapper;

    @Override
    public ProjectResponse createProject(ProjectRequest request) {
        Project project = projectMapper.toEntity(request);
        Project saved = projectDao.save(project);
        return projectMapper.toResponse(saved);
    }

    @Override
    public List<ProjectResponse> getAllProjects() {
        return projectDao.findAll().stream()
                .map(projectMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProjectResponse getProjectById(Long id) {
        Project project = projectDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with ID: " + id));
        return projectMapper.toResponse(project);
    }

    @Override
    public ProjectResponse updateProject(Long id, ProjectRequest request) {
        Project existing = projectDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with ID: " + id));

        // Update only necessary fields
        existing.setTitle(request.getTitle());
        existing.setDescription(request.getDescription());
        existing.setBudget(request.getBudget());
        existing.setDeadline(request.getDeadline());
        existing.setApproved(request.isApproved());
        existing.setCompleted(request.isCompleted());
        existing.setActive(request.isActive());


        Project updated = projectDao.save(existing);
        return projectMapper.toResponse(updated);
    }

    @Override
    public void deleteProject(Long id) {
        Project project = projectDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with ID: " + id));
        projectDao.delete(project);
    }
}
