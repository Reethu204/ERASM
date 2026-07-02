package com.erasm.serviceimpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.erasm.dto.request.CertificationRequest;
import com.erasm.dto.response.CertificationResponse;
import com.erasm.entity.Certification;
import com.erasm.entity.Employee;
import com.erasm.entity.User;
import com.erasm.exception.ResourceNotFoundException;
import com.erasm.repository.CertificationRepository;
import com.erasm.repository.EmployeeRepository;
import com.erasm.service.AuditLogService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CertificationServiceImplTest {

    @Mock
    private CertificationRepository certificationRepository;

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private AuditLogService auditLogService;

    @InjectMocks
    private CertificationServiceImpl certificationService;

    @Test
    void addCertification_ShouldAddCertificationSuccessfully() {

        CertificationRequest request = new CertificationRequest();

        request.setEmployeeId(1L);
        request.setCertificationName("AWS");
        request.setIssuingOrganization("Amazon");
        request.setIssueDate(LocalDate.now());
        request.setExpiryDate(LocalDate.now().plusYears(2));

        User user = new User();
        user.setEmail("john@gmail.com");

        Employee employee = new Employee();
        employee.setUser(user);

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        CertificationResponse response =
                certificationService.addCertification(request);

        assertNotNull(response);

        verify(certificationRepository).save(any(Certification.class));
        verify(auditLogService).saveLog(anyString(), anyString());
    }

    @Test
    void getCertification_ShouldReturnCertification() {

        Certification certification = new Certification();

        certification.setCertificationId(1L);
        certification.setCertificationName("AWS");
        certification.setIssuingOrganization("Amazon");
        certification.setIssueDate(LocalDate.now());
        certification.setExpiryDate(LocalDate.now().plusYears(2));

        when(certificationRepository.findById(1L))
                .thenReturn(Optional.of(certification));

        CertificationResponse response =
                certificationService.getCertification(1L);

        assertEquals("AWS", response.getCertificationName());
    }

    @Test
    void getAllCertifications_ShouldReturnList() {

        Certification certification = new Certification();
        certification.setCertificationName("AWS");

        when(certificationRepository.findAll())
                .thenReturn(List.of(certification));

        List<CertificationResponse> list =
                certificationService.getAllCertifications();

        assertEquals(1, list.size());
    }

    @Test
    void deleteCertification_ShouldDeleteCertification() {

        Certification certification = new Certification();
        certification.setCertificationName("AWS");

        when(certificationRepository.findById(1L))
                .thenReturn(Optional.of(certification));

        certificationService.deleteCertification(1L);

        verify(certificationRepository).delete(certification);
    }

    @Test
    void addCertification_ShouldThrowEmployeeNotFound() {

        CertificationRequest request = new CertificationRequest();
        request.setEmployeeId(1L);

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> certificationService.addCertification(request)
        );
    }

    @Test
    void getCertification_ShouldThrowCertificationNotFound() {

        when(certificationRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> certificationService.getCertification(1L)
        );
    }

}