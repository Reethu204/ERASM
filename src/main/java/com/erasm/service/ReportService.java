package com.erasm.service;

import java.util.List;

import com.erasm.dto.response.ReportResponse;

public interface ReportService {

    List<ReportResponse> getAllocationReport();

}