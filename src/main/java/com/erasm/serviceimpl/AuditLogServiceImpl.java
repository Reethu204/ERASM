package com.erasm.serviceimpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.erasm.dto.response.AuditLogResponse;
import com.erasm.entity.AuditLog;
import com.erasm.repository.AuditLogRepository;
import com.erasm.service.AuditLogService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Service
public class AuditLogServiceImpl implements AuditLogService {

    private final AuditLogRepository auditLogRepository;
    private static final Logger logger =
            LoggerFactory.getLogger(AuditLogServiceImpl.class);

    public AuditLogServiceImpl(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    @Override
    public void saveLog(String action, String username) {

        AuditLog log = new AuditLog();

        log.setAction(action);
        log.setUsername(username);
        log.setActionTime(LocalDateTime.now());

        auditLogRepository.save(log);
        logger.info("Audit log saved. Action: {} User: {}",
                action,
                username);
    }

    @Override
    public List<AuditLogResponse> getAllLogs() {
    	logger.info("Fetching all audit logs.");
        return auditLogRepository.findAll()
                .stream()
                .map(log -> new AuditLogResponse(
                        log.getAuditId(),
                        log.getAction(),
                        log.getUsername(),
                        log.getActionTime()))
                .collect(Collectors.toList());
    }
}
