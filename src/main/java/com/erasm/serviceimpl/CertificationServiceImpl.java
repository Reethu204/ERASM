package com.erasm.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erasm.dto.request.CertificationRequest;
import com.erasm.dto.response.CertificationResponse;
import com.erasm.entity.Certification;
import com.erasm.entity.Employee;
import com.erasm.exception.ResourceNotFoundException;
import com.erasm.repository.CertificationRepository;
import com.erasm.repository.EmployeeRepository;
import com.erasm.service.AuditLogService;
import com.erasm.service.CertificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class CertificationServiceImpl implements CertificationService {

    private final CertificationRepository certificationRepository;
    private final EmployeeRepository employeeRepository;
    private final AuditLogService auditLogService;
    private static final Logger logger =
            LoggerFactory.getLogger(CertificationServiceImpl.class);
    public CertificationServiceImpl(
            CertificationRepository certificationRepository,
            EmployeeRepository employeeRepository,
            AuditLogService auditLogService) {

        this.certificationRepository = certificationRepository;
        this.employeeRepository = employeeRepository;
        this.auditLogService = auditLogService;
    }
    @Override
    public CertificationResponse addCertification(CertificationRequest request) {
    	 logger.info("Adding certification {}", request.getCertificationName());
        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found."));

        Certification certification = new Certification();

        certification.setCertificationName(request.getCertificationName());
        certification.setIssuingOrganization(request.getIssuingOrganization());
        certification.setIssueDate(request.getIssueDate());
        certification.setExpiryDate(request.getExpiryDate());
        certification.setEmployee(employee);
       

        certification = certificationRepository.save(certification);
        logger.info("Certification added successfully with ID {}",
                certification.getCertificationId());
        auditLogService.saveLog(
                "Certification Added",
                certification.getCertificationName());

        CertificationResponse response = new CertificationResponse();

        response.setCertificationId(certification.getCertificationId());
        response.setCertificationName(certification.getCertificationName());
        response.setIssuingOrganization(certification.getIssuingOrganization());
        response.setIssueDate(certification.getIssueDate());
        response.setExpiryDate(certification.getExpiryDate());

        return response;
    }

    @Override
    public CertificationResponse updateCertification(Long certificationId,
                                                     CertificationRequest request) {
    	logger.info("Updating certification with ID {}", certificationId);
        Certification certification = certificationRepository.findById(certificationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Certification not found."));

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found."));

        certification.setCertificationName(request.getCertificationName());
        certification.setIssuingOrganization(request.getIssuingOrganization());
        certification.setIssueDate(request.getIssueDate());
        certification.setExpiryDate(request.getExpiryDate());
        certification.setEmployee(employee);

        certification = certificationRepository.save(certification);
        logger.info("Certification updated successfully with ID {}",
                certification.getCertificationId());
        auditLogService.saveLog(
                "Certification Updated",
                certification.getCertificationName());

        CertificationResponse response = new CertificationResponse();

        response.setCertificationId(certification.getCertificationId());
        response.setCertificationName(certification.getCertificationName());
        response.setIssuingOrganization(certification.getIssuingOrganization());
        response.setIssueDate(certification.getIssueDate());
        response.setExpiryDate(certification.getExpiryDate());

        return response;
    }

    @Override
    public void deleteCertification(Long certificationId) {
    	logger.info("Deleting certification {}", certificationId);

        Certification certification = certificationRepository.findById(certificationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Certification not found."));
        auditLogService.saveLog(
                "Certification Deleted",
                certification.getCertificationName());
        certificationRepository.delete(certification);
        logger.info("Certification deleted successfully.");
    }

    @Override
    public CertificationResponse getCertification(Long certificationId) {
    	logger.info("Fetching certification {}", certificationId);
        Certification certification = certificationRepository.findById(certificationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Certification not found."));

        CertificationResponse response = new CertificationResponse();

        response.setCertificationId(certification.getCertificationId());
        response.setCertificationName(certification.getCertificationName());
        response.setIssuingOrganization(certification.getIssuingOrganization());
        response.setIssueDate(certification.getIssueDate());
        response.setExpiryDate(certification.getExpiryDate());
        logger.info("Certification fetched successfully.");
        return response;
    }
    @Override
    public List<CertificationResponse> getAllCertifications() {
    	logger.info("Fetching all certifications");
        return certificationRepository.findAll()
                .stream()
                .map(certification -> {

                    CertificationResponse response = new CertificationResponse();

                    response.setCertificationId(certification.getCertificationId());
                    response.setCertificationName(certification.getCertificationName());
                    response.setIssuingOrganization(certification.getIssuingOrganization());
                    response.setIssueDate(certification.getIssueDate());
                    response.setExpiryDate(certification.getExpiryDate());
                    logger.info("Total certifications found: {}",
                            certificationRepository.count());
                    return response;
                })
                .toList();
    }
}