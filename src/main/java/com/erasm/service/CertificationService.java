package com.erasm.service;

import java.util.List;

import com.erasm.dto.request.CertificationRequest;
import com.erasm.dto.response.CertificationResponse;

public interface CertificationService {

    CertificationResponse addCertification(CertificationRequest request);

    CertificationResponse updateCertification(Long certificationId,
                                              CertificationRequest request);

    void deleteCertification(Long certificationId);

    CertificationResponse getCertification(Long certificationId);

    List<CertificationResponse> getAllCertifications();

}