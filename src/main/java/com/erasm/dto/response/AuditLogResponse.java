package com.erasm.dto.response;

import java.time.LocalDateTime;

public class AuditLogResponse {

    private Long auditId;
    private String action;
    private String username;
    private LocalDateTime actionTime;

    public AuditLogResponse() {
    }

    public AuditLogResponse(Long auditId,
                            String action,
                            String username,
                            LocalDateTime actionTime) {

        this.auditId = auditId;
        this.action = action;
        this.username = username;
        this.actionTime = actionTime;
    }

    public Long getAuditId() {
        return auditId;
    }

    public void setAuditId(Long auditId) {
        this.auditId = auditId;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public LocalDateTime getActionTime() {
        return actionTime;
    }

    public void setActionTime(LocalDateTime actionTime) {
        this.actionTime = actionTime;
    }
}