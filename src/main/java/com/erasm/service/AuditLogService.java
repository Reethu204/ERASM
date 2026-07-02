package com.erasm.service;

import java.util.List;

import com.erasm.dto.response.AuditLogResponse;

public interface AuditLogService {

    void saveLog(String action, String username);

    List<AuditLogResponse> getAllLogs();

}
