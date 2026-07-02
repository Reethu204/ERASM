package com.erasm.serviceimpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import com.erasm.dto.request.SkillRequest;
import com.erasm.dto.response.SkillResponse;
import com.erasm.entity.Skill;
import com.erasm.exception.DuplicateResourceException;
import com.erasm.exception.ResourceNotFoundException;
import com.erasm.repository.SkillRepository;
import com.erasm.service.AuditLogService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class SkillServiceImplTest {

    @Mock
    private SkillRepository skillRepository;

    @Mock
    private AuditLogService auditLogService;

    @InjectMocks
    private SkillServiceImpl skillService;

    @Test
    void addSkill_ShouldAddSkillSuccessfully() {

        SkillRequest request = new SkillRequest();
        request.setSkillName("Java");
        request.setSkillCategory("Programming");
        request.setDescription("Core Java");

        when(skillRepository.existsBySkillName("Java"))
                .thenReturn(false);

        SkillResponse response = skillService.addSkill(request);

        assertNotNull(response);

        verify(skillRepository).save(any(Skill.class));
        verify(auditLogService).saveLog(anyString(), anyString());
    }

    @Test
    void getSkillById_ShouldReturnSkill() {

        Skill skill = new Skill();
        skill.setSkillId(1L);
        skill.setSkillName("Java");
        skill.setSkillCategory("Programming");
        skill.setDescription("Core Java");

        when(skillRepository.findById(1L))
                .thenReturn(Optional.of(skill));

        SkillResponse response = skillService.getSkillById(1L);

        assertEquals("Java", response.getSkillName());
    }

    @Test
    void getAllSkills_ShouldReturnList() {

        Skill skill = new Skill();
        skill.setSkillName("Java");

        when(skillRepository.findAll())
                .thenReturn(List.of(skill));

        List<SkillResponse> list = skillService.getAllSkills();

        assertEquals(1, list.size());
    }

    @Test
    void deleteSkill_ShouldDeleteSkill() {

        Skill skill = new Skill();
        skill.setSkillName("Java");

        when(skillRepository.findById(1L))
                .thenReturn(Optional.of(skill));

        skillService.deleteSkill(1L);

        verify(skillRepository).delete(skill);
    }

    @Test
    void addSkill_ShouldThrowDuplicateException() {

        SkillRequest request = new SkillRequest();
        request.setSkillName("Java");

        when(skillRepository.existsBySkillName("Java"))
                .thenReturn(true);

        assertThrows(
                DuplicateResourceException.class,
                () -> skillService.addSkill(request)
        );
    }

    @Test
    void getSkill_ShouldThrowNotFoundException() {

        when(skillRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> skillService.getSkillById(1L)
        );
    }
}