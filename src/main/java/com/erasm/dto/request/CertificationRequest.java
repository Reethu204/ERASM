package com.erasm.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CertificationRequest {


    @NotNull(message = "Employee id is required")
    private Long employeeId;


    @NotBlank(message = "Certification name is required")
    private String certificationName;


    @NotBlank(message = "Issuing organization is required")
    private String issuingOrganization;


    @NotNull(message = "Issue date is required")
    private LocalDate issueDate;


    private LocalDate expiryDate;



    public CertificationRequest() {
    }



    public CertificationRequest(Long employeeId,
                                String certificationName,
                                String issuingOrganization,
                                LocalDate issueDate,
                                LocalDate expiryDate) {

        this.employeeId = employeeId;
        this.certificationName = certificationName;
        this.issuingOrganization = issuingOrganization;
        this.issueDate = issueDate;
        this.expiryDate = expiryDate;
    }



    public Long getEmployeeId() {
        return employeeId;
    }


    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }



    public String getCertificationName() {
        return certificationName;
    }


    public void setCertificationName(String certificationName) {
        this.certificationName = certificationName;
    }



    public String getIssuingOrganization() {
        return issuingOrganization;
    }


    public void setIssuingOrganization(String issuingOrganization) {
        this.issuingOrganization = issuingOrganization;
    }



    public LocalDate getIssueDate() {
        return issueDate;
    }


    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }



    public LocalDate getExpiryDate() {
        return expiryDate;
    }


    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

}