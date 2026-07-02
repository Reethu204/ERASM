package com.erasm.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EmployeeRequest {


    @NotBlank(message = "Full name is required")
    private String fullName;


    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;


    @NotBlank(message = "Password is required")
    private String password;


    @NotBlank(message = "Employee code is required")
    private String employeeCode;


    @NotBlank(message = "Department is required")
    private String department;


    @NotBlank(message = "Designation is required")
    private String designation;


    @NotNull(message = "Experience is required")
    private Double experience;


    @NotBlank(message = "Status is required")
    private String status;


    @NotNull(message = "Role is required")
    private Long roleId;



    public EmployeeRequest() {
    }



    public EmployeeRequest(String fullName, String email, String password,
                           String employeeCode, String department,
                           String designation, Double experience,
                           String status, Long roleId) {

        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.employeeCode = employeeCode;
        this.department = department;
        this.designation = designation;
        this.experience = experience;
        this.status = status;
        this.roleId = roleId;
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


    public String getPassword() {
        return password;
    }


    public void setPassword(String password) {
        this.password = password;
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


    public Long getRoleId() {
        return roleId;
    }


    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

}