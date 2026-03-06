package com.dev.report.services;

import com.dev.report.exceltemplates.XlsReportMea3_1;
import com.dev.report.models.list.DataReportModel;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.SneakyThrows;
import org.apache.poi.poifs.filesystem.POIFSStream;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExportExcelFile {

    @SneakyThrows
    public static void generateExcelFile300(XSSFWorkbook workbook, HttpServletResponse response, String fileName) {
        DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss");
        String currentDateTime = dateFormatter.format(new Date());

        String header = "attachment;filename=\"" + fileName + currentDateTime + ".xlsx\"";
        header = new String(header.getBytes("UTF8"), "ISO8859-1");
        response.setHeader("Content-disposition", header);
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("UTF-8");

        ServletOutputStream outputStream = response.getOutputStream();

        workbook.write(outputStream);
        workbook.close();

        outputStream.flush();
        outputStream.close();
    }
}
