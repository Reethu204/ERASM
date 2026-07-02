package com.erasm.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id")
    private Long employeeId;

    @Column(nullable = false, unique = true)
    private String employeeCode;

    @Column(nullable = false)
    private String department;

    @Column(nullable = false)
    private String designation;

    @Column(nullable = false)
    private Double experience;

    @Column(nullable = false)
    private String status;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @ManyToOne
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    public Employee() {
    }

    public Employee(Long employeeId,
                    String employeeCode,
                    String department,
                    String designation,
                    Double experience,
                    String status,
                    User user,
                    Role role) {

        this.employeeId = employeeId;
        this.employeeCode = employeeCode;
        this.department = department;
        this.designation = designation;
        this.experience = experience;
        this.status = status;
        this.user = user;
        this.role = role;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private java.util.List<EmployeeSkill> employeeSkills =
            new java.util.ArrayList<>();
    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private java.util.List<Certification> certifications =
            new java.util.ArrayList<>();
    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private java.util.List<Allocation> allocations =
            new java.util.ArrayList<>();
    public java.util.List<EmployeeSkill> getEmployeeSkills() {
        return employeeSkills;
    }
    public java.util.List<Certification> getCertifications() {
        return certifications;
    }

    public void setCertifications(java.util.List<Certification> certifications) {
        this.certifications = certifications;
    }

    public void setEmployeeSkills(java.util.List<EmployeeSkill> employeeSkills) {
        this.employeeSkills = employeeSkills;
    }
    public java.util.List<Allocation> getAllocations() {
        return allocations;
    }

    public void setAllocations(java.util.List<Allocation> allocations) {
        this.allocations = allocations;
    }
}