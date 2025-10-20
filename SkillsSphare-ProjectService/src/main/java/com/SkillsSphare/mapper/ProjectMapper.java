package com.SkillsSphare.mapper;



import com.SkillsSphare.dto.ProjectRequest;
import com.SkillsSphare.dto.ProjectResponse;
import com.SkillsSphare.model.Project;
import org.springframework.stereotype.Component;

@Component
public class ProjectMapper {

    public Project toEntity(ProjectRequest dto){
        return Project.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .budget(dto.getBudget())
                .clientId(dto.getClientId())
                .deadline(dto.getDeadline())
                .category(dto.getCategory())
                .build();

    }
    public ProjectResponse toResponse(Project project){
        return ProjectResponse.builder()
                .id(project.getId())
                .title(project.getTitle())
                .description(project.getDescription())
                .budget(project.getBudget())
                .clientId(project.getClientId())
                .deadline(project.getDeadline())
                .category(project.getCategory())
                .isActive(project.isActive())
                .isApproved(project.isApproved())
                .isCompleted(project.isCompleted())
                .totalBids(project.getTotalBids())
                .createdAt(project.getCreatedAt())
                .build();
    }
}
