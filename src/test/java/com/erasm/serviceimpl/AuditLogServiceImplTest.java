package com.erasm.serviceimpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasm.dto.response.AuditLogResponse;
import com.erasm.entity.AuditLog;
import com.erasm.repository.AuditLogRepository;

@ExtendWith(MockitoExtension.class)
class AuditLogServiceImplTest {

    @Mock
    private AuditLogRepository auditLogRepository;

    @InjectMocks
    private AuditLogServiceImpl auditLogService;

    @Test
    void saveLog_ShouldSave() {

        auditLogService.saveLog("LOGIN", "admin");

        verify(auditLogRepository).save(any(AuditLog.class));
    }

    @Test
    void getAllLogs_ShouldReturnList() {

        AuditLog log = new AuditLog();

        log.setAuditId(1L);
        log.setAction("LOGIN");
        log.setUsername("admin");

        when(auditLogRepository.findAll())
                .thenReturn(List.of(log));

        List<AuditLogResponse> list =
                auditLogService.getAllLogs();

        assertEquals(1, list.size());
    }

}