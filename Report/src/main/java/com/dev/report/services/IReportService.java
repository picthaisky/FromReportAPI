package com.dev.report.services;

import com.dev.report.models.list.DataReportModel;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;

public interface IReportService {
    ResponseEntity<DataReportModel> getDataReport301(DataReportModel data, HttpServletRequest request, HttpServletResponse response);
}
