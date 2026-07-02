package com.erasm.dto.response;

public class EmployeeResponse {

    private Long employeeId;
    private String fullName;
    private String email;
    private String employeeCode;
    private String department;
    private String designation;
    private Double experience;
    private String status;
    private String roleName;

    public EmployeeResponse() {
    }

    public EmployeeResponse(Long employeeId, String fullName,
                            String email, String employeeCode,
                            String department, String designation,
                            Double experience, String status,
                            String roleName) {

        this.employeeId = employeeId;
        this.fullName = fullName;
        this.email = email;
        this.employeeCode = employeeCode;
        this.department = department;
        this.designation = designation;
        this.experience = experience;
        this.status = status;
        this.roleName = roleName;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public Double getExperience() {
        return experience;
    }

    public void setExperience(Double experience) {
        this.experience = experience;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

}