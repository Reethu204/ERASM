package com.erasm.service;

import java.util.List;

import com.erasm.dto.request.SkillRequest;
import com.erasm.dto.response.SkillResponse;

public interface SkillService {

    SkillResponse addSkill(SkillRequest request);

    SkillResponse updateSkill(Long skillId, SkillRequest request);

    void deleteSkill(Long skillId);

    SkillResponse getSkill(Long skillId);

    List<SkillResponse> getAllSkills();

	SkillResponse getSkillById(Long skillId);

}