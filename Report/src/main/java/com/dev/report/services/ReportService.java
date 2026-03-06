package com.dev.report.services;

import com.dev.report.exceltemplates.XlsReportMea3_1;
import com.dev.report.models.list.DataReportModel;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class ReportService implements IReportService {

    @Override
    public ResponseEntity<DataReportModel> getDataReport301(DataReportModel data, HttpServletRequest request, HttpServletResponse response) {
        String fileName = "reportMea3.1-";
        XSSFWorkbook workbook = new XSSFWorkbook();
        XlsReportMea3_1 generator = new XlsReportMea3_1(data,workbook);
        generator.generateExcelFile(response,fileName);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
