package com.erasm.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.erasm.dto.request.SkillRequest;
import com.erasm.dto.response.SkillResponse;
import com.erasm.entity.Skill;
import com.erasm.exception.DuplicateResourceException;
import com.erasm.exception.ResourceNotFoundException;
import com.erasm.repository.SkillRepository;
import com.erasm.service.AuditLogService;
import com.erasm.service.SkillService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Service
public class SkillServiceImpl implements SkillService {

    private final SkillRepository skillRepository;
    private final AuditLogService auditLogService;
    private static final Logger logger =
            LoggerFactory.getLogger(SkillServiceImpl.class);
    public SkillServiceImpl(
            SkillRepository skillRepository,
            AuditLogService auditLogService) {

        this.skillRepository = skillRepository;
        this.auditLogService = auditLogService;
    }

    @Override
    public SkillResponse addSkill(SkillRequest request) {
    	logger.info("Adding skill: {}", request.getSkillName());
    	logger.warn("Skill already exists: {}", request.getSkillName());
        if (skillRepository.existsBySkillName(request.getSkillName())) {
            throw new DuplicateResourceException("Skill already exists.");
        }

        Skill skill = new Skill();

        skill.setSkillName(request.getSkillName());
        skill.setSkillCategory(request.getSkillCategory());
        skill.setDescription(request.getDescription());

        skill = skillRepository.save(skill);
        auditLogService.saveLog(
                "Skill Added",
                skill.getSkillName());
        logger.info("Skill added successfully.");
        return mapToResponse(skill);
    }

    @Override
    public SkillResponse updateSkill(Long skillId, SkillRequest request) {
    	logger.info("Updating skill ID: {}", skillId);
        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Skill not found."));

        logger.warn("Duplicate skill name: {}", request.getSkillName());
        if (!skill.getSkillName().equalsIgnoreCase(request.getSkillName())
                && skillRepository.existsBySkillName(request.getSkillName())) {

            throw new DuplicateResourceException("Skill already exists.");
        }

        skill.setSkillName(request.getSkillName());
        skill.setSkillCategory(request.getSkillCategory());
        skill.setDescription(request.getDescription());

        skill = skillRepository.save(skill);
        auditLogService.saveLog(
                "Skill Updated",
                skill.getSkillName());
        logger.info("Skill updated successfully.");
        return mapToResponse(skill);
    }

    @Override
    public void deleteSkill(Long skillId) {
    	logger.info("Deleting skill ID: {}", skillId);
        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Skill not found."));
        auditLogService.saveLog(
                "Skill Deleted",
                skill.getSkillName());
        logger.info("Skill deleted successfully.");
        skillRepository.delete(skill);
    }

    @Override
    public SkillResponse getSkillById(Long skillId) {
    	logger.info("Fetching skill ID: {}", skillId);
        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Skill not found."));
        logger.info("Skill fetched successfully.");
        return mapToResponse(skill);
    }

    @Override
    public List<SkillResponse> getAllSkills() {
    	logger.info("Fetching all skills.");
    	logger.info("Skills fetched successfully.");
        return skillRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
        
    }

  
    private SkillResponse mapToResponse(Skill skill) {

        SkillResponse response = new SkillResponse();

        response.setSkillId(skill.getSkillId());
        response.setSkillName(skill.getSkillName());
        response.setSkillCategory(skill.getSkillCategory());
        response.setDescription(skill.getDescription());

        return response;
    }

    @Override
    public SkillResponse getSkill(Long skillId) {

        logger.info("Fetching skill ID: {}", skillId);

        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Skill not found."));

        logger.info("Skill fetched successfully.");

        return mapToResponse(skill);
    }
}