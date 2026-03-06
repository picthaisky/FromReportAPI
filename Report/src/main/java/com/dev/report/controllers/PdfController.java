package com.dev.report.controllers;

import com.dev.report.models.Report01;
import com.dev.report.models.Report04;
import com.itextpdf.io.source.ByteArrayOutputStream;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.beans.factory.annotation.Value;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pdf")
public class PdfController {
    @Value("${template.pathPrefix}")
    private String pathPrefix;

    @GetMapping("/report01")
    public ResponseEntity<byte[]> getReport01() {

        try {
            // create employee data
//            Report01 test = new Report01("ref1234", "12345", "67890","Ca1234","Ui1234","Test Electric","test name",
//            "area51","normal","01/01/2023","All Sunday","RE1234","100","1","one hundred","01/02/2023",
//            "Test Name","Tax1234","ref5678","test","100","one hundred","11/01/2023","area51","022347171","022681140"
//            );

            List<Report01> list = new ArrayList<Report01>();
           // list.add(test);

            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(list);

            String filePath = ResourceUtils.getFile(pathPrefix+"templates/report01.jrxml").getAbsolutePath();

            Map<String, Object> parameters = new HashMap<String, Object>();

            JasperReport report = JasperCompileManager.compileReport(filePath);

            JasperPrint print = JasperFillManager.fillReport(report, parameters, dataSource);
            // JasperPrint print = JasperFillManager.fillReport(report, parameters, new
            // JREmptyDataSource());

            byte[] byteArray = JasperExportManager.exportReportToPdf(print);

            HttpHeaders headers = new HttpHeaders();
            // set the PDF format
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", "report01.pdf");
            // create the report in PDF format
            System.out.println("Report Created...");
            return new ResponseEntity<byte[]>(byteArray, headers, HttpStatus.OK);

        } catch (Exception e) {
            System.out.println("Exception while creating report");
            return new ResponseEntity<byte[]>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/report02")
    public ResponseEntity<byte[]> getReport02() {

        try {

            String filePath01 = ResourceUtils.getFile(pathPrefix+"templates/report02-01.jrxml").getAbsolutePath();
            String filePath02 = ResourceUtils.getFile(pathPrefix+"templates/report02-02.jrxml").getAbsolutePath();
            String filePath03 = ResourceUtils.getFile(pathPrefix+"templates/report02-03.jrxml").getAbsolutePath();
            String filePath04 = ResourceUtils.getFile(pathPrefix+"templates/report02-04.jrxml").getAbsolutePath();
            String filePath05 = ResourceUtils.getFile(pathPrefix+"templates/report02-05.jrxml").getAbsolutePath();
            String filePath06 = ResourceUtils.getFile(pathPrefix+"templates/report02-06.jrxml").getAbsolutePath();
            String filePath07 = ResourceUtils.getFile(pathPrefix+"templates/report02-07.jrxml").getAbsolutePath();
            String filePath08 = ResourceUtils.getFile(pathPrefix+"templates/report02-08.jrxml").getAbsolutePath();
            // dynamic parameters required for report
            Map<String, Object> parameters = new HashMap<String, Object>();

            JasperReport report01 = JasperCompileManager.compileReport(filePath01);
            JasperReport report02 = JasperCompileManager.compileReport(filePath02);
            JasperReport report03 = JasperCompileManager.compileReport(filePath03);
            JasperReport report04 = JasperCompileManager.compileReport(filePath04);
            JasperReport report05 = JasperCompileManager.compileReport(filePath05);
            JasperReport report06 = JasperCompileManager.compileReport(filePath06);
            JasperReport report07 = JasperCompileManager.compileReport(filePath07);
            JasperReport report08 = JasperCompileManager.compileReport(filePath08);

            JasperPrint print01 = JasperFillManager.fillReport(report01, parameters, new JREmptyDataSource());
            JasperPrint print02 = JasperFillManager.fillReport(report02, parameters, new JREmptyDataSource());
            JasperPrint print03 = JasperFillManager.fillReport(report03, parameters, new JREmptyDataSource());
            JasperPrint print04 = JasperFillManager.fillReport(report04, parameters, new JREmptyDataSource());
            JasperPrint print05 = JasperFillManager.fillReport(report05, parameters, new JREmptyDataSource());
            JasperPrint print06 = JasperFillManager.fillReport(report06, parameters, new JREmptyDataSource());
            JasperPrint print07 = JasperFillManager.fillReport(report07, parameters, new JREmptyDataSource());
            JasperPrint print08 = JasperFillManager.fillReport(report08, parameters, new JREmptyDataSource());

            List Pages02 = print02.getPages();
            List Pages03 = print03.getPages();
            List Pages04 = print04.getPages();
            List Pages05 = print05.getPages();
            List Pages06 = print06.getPages();
            List Pages07 = print07.getPages();
            List Pages08 = print08.getPages();

            for (int i = 0; i < Pages02.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages02.get(i);
                print01.addPage(object);
            }

            for (int i = 0; i < Pages03.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages03.get(i);
                print01.addPage(object);
            }

            for (int i = 0; i < Pages04.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages04.get(i);
                print01.addPage(object);
            }

            for (int i = 0; i < Pages05.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages05.get(i);
                print01.addPage(object);
            }

            for (int i = 0; i < Pages06.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages06.get(i);
                print01.addPage(object);
            }

            for (int i = 0; i < Pages07.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages07.get(i);
                print01.addPage(object);
            }

            for (int i = 0; i < Pages08.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages08.get(i);
                print01.addPage(object);
            }

            byte[] byteArray = JasperExportManager.exportReportToPdf(print01);

            HttpHeaders headers = new HttpHeaders();
            // set the PDF format
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", "report02.pdf");
            // create the report in PDF format
            System.out.println("Report Created...");
            return new ResponseEntity<byte[]>(byteArray, headers, HttpStatus.OK);

        } catch (Exception e) {
            System.out.println("Exception while creating report");
            return new ResponseEntity<byte[]>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/report03")
    public ResponseEntity<byte[]> getReport03() {

        try {

            String filePath01 = ResourceUtils.getFile(pathPrefix+"templates/report03-01.jrxml").getAbsolutePath();
            String filePath02 = ResourceUtils.getFile(pathPrefix+"templates/report03-02.jrxml").getAbsolutePath();
            String filePath03 = ResourceUtils.getFile(pathPrefix+"templates/report03-03.jrxml").getAbsolutePath();
            String filePath04 = ResourceUtils.getFile(pathPrefix+"templates/report03-04.jrxml").getAbsolutePath();
            String filePath05 = ResourceUtils.getFile(pathPrefix+"templates/report03-05.jrxml").getAbsolutePath();
            String filePath06 = ResourceUtils.getFile(pathPrefix+"templates/report03-06.jrxml").getAbsolutePath();
            String filePath07 = ResourceUtils.getFile(pathPrefix+"templates/report03-07.jrxml").getAbsolutePath();
            // dynamic parameters required for report
            Map<String, Object> parameters = new HashMap<String, Object>();

            JasperReport report01 = JasperCompileManager.compileReport(filePath01);
            JasperReport report02 = JasperCompileManager.compileReport(filePath02);
            JasperReport report03 = JasperCompileManager.compileReport(filePath03);
            JasperReport report04 = JasperCompileManager.compileReport(filePath04);
            JasperReport report05 = JasperCompileManager.compileReport(filePath05);
            JasperReport report06 = JasperCompileManager.compileReport(filePath06);
            JasperReport report07 = JasperCompileManager.compileReport(filePath07);

            JasperPrint print01 = JasperFillManager.fillReport(report01, parameters, new JREmptyDataSource());
            JasperPrint print02 = JasperFillManager.fillReport(report02, parameters, new JREmptyDataSource());
            JasperPrint print03 = JasperFillManager.fillReport(report03, parameters, new JREmptyDataSource());
            JasperPrint print04 = JasperFillManager.fillReport(report04, parameters, new JREmptyDataSource());
            JasperPrint print05 = JasperFillManager.fillReport(report05, parameters, new JREmptyDataSource());
            JasperPrint print06 = JasperFillManager.fillReport(report06, parameters, new JREmptyDataSource());
            JasperPrint print07 = JasperFillManager.fillReport(report07, parameters, new JREmptyDataSource());

            List Pages02 = print02.getPages();
            List Pages03 = print03.getPages();
            List Pages04 = print04.getPages();
            List Pages05 = print05.getPages();
            List Pages06 = print06.getPages();
            List Pages07 = print07.getPages();

            for (int i = 0; i < Pages02.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages02.get(i);
                print01.addPage(object);
            }

            for (int i = 0; i < Pages03.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages03.get(i);
                print01.addPage(object);
            }

            for (int i = 0; i < Pages04.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages04.get(i);
                print01.addPage(object);
            }

            for (int i = 0; i < Pages05.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages05.get(i);
                print01.addPage(object);
            }

            for (int i = 0; i < Pages06.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages06.get(i);
                print01.addPage(object);
            }

            for (int i = 0; i < Pages07.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages07.get(i);
                print01.addPage(object);
            }



            byte[] byteArray = JasperExportManager.exportReportToPdf(print01);

            HttpHeaders headers = new HttpHeaders();
            // set the PDF format
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", "report03.pdf");
            // create the report in PDF format
            System.out.println("Report Created...");
            return new ResponseEntity<byte[]>(byteArray, headers, HttpStatus.OK);

        } catch (Exception e) {
            System.out.println("Exception while creating report");
            return new ResponseEntity<byte[]>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/report04")
    public ResponseEntity<byte[]> getReport04() {

        try {
            // create employee data
            //Report04 test = new Report04("testInstall", "testAuth01", "testName","testAdd","testAuth02" );

            List<Report04> list = new ArrayList<Report04>();
            //list.add(test);

            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(list);
            JRBeanCollectionDataSource dataSource2 = new JRBeanCollectionDataSource(list);

            String filePath01 = ResourceUtils.getFile(pathPrefix+"templates/report04-01.jrxml").getAbsolutePath();
            String filePath02 = ResourceUtils.getFile(pathPrefix+"templates/report04-02.jrxml").getAbsolutePath();
            String filePath03 = ResourceUtils.getFile(pathPrefix+"templates/report04-03.jrxml").getAbsolutePath();

            // dynamic parameters required for report
            Map<String, Object> parameters = new HashMap<String, Object>();
            // parameters.put("refNo", "V-PRO-DEV");
            // empParams.put("employeeData", dataSource);

            JasperReport report01 = JasperCompileManager.compileReport(filePath01);
            JasperReport report02 = JasperCompileManager.compileReport(filePath02);
            JasperReport report03 = JasperCompileManager.compileReport(filePath03);

            
            // JasperPrint print01 = JasperFillManager.fillReport(report01, parameters, dataSource);
            // JasperPrint print02 = JasperFillManager.fillReport(report02, parameters, dataSource);
            // JasperPrint print03 = JasperFillManager.fillReport(report03, parameters, dataSource);
            JasperPrint print01 = JasperFillManager.fillReport(report01, parameters, dataSource);
            JasperPrint print02 = JasperFillManager.fillReport(report02, parameters, new JREmptyDataSource());
            JasperPrint print03 = JasperFillManager.fillReport(report03, parameters, dataSource2);
         
            
            List Pages02 = print02.getPages();
            List Pages03 = print03.getPages();
  
            for (int i = 0; i < Pages02.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages02.get(i);
                print01.addPage(object);
            }

            for (int i = 0; i < Pages03.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages03.get(i);
                print01.addPage(object);
            }


            byte[] byteArray = JasperExportManager.exportReportToPdf(print01);

            HttpHeaders headers = new HttpHeaders();
            // set the PDF format
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", "report04.pdf");
            // create the report in PDF format
            System.out.println("Report Created...");
            return new ResponseEntity<byte[]>(byteArray, headers, HttpStatus.OK);

        } catch (Exception e) {
            System.out.println("Exception while creating report");
            return new ResponseEntity<byte[]>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
