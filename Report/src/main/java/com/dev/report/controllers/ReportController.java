package com.dev.report.controllers;

import com.dev.report.models.list.DataReportModel;
import com.dev.report.services.IReportService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/exportReport")
public class ReportController {
    @Autowired
    private IReportService service;
    @PostMapping(value = "/reportMea3.1", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DataReportModel> exportIntoExcelFile(@RequestBody DataReportModel data, HttpServletRequest request, HttpServletResponse response) {
        DataReportModel entity = service.getDataReport301(data, request, response).getBody();
        if(entity == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(entity, HttpStatus.OK);
    }
}
