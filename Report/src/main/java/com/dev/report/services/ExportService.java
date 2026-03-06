package com.dev.report.services;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import org.springframework.http.HttpHeaders;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

public class ExportService {
    //<editor-fold defaultstate="collapsed" desc="exportTo....">
    public static void exportPDF(JasperPrint jasperPrint, HttpServletResponse response, String fileName) throws IOException {
        ServletOutputStream outputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            JasperExportManager.exportReportToPdfStream(jasperPrint, byteArrayOutputStream);

            String header = "inline;filename=\"" + fileName + ".pdf\"";
            header = new String(header.getBytes("UTF8"), "ISO8859-1");
            response.setHeader("Content-disposition", header);
            response.setContentType("application/pdf;charset=UTF-8");

            response.getOutputStream().write(byteArrayOutputStream.toByteArray());
            response.getOutputStream().flush();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (outputStream != null) {
                outputStream.close();
            }
        }
    }

    public static void exportPDF(List<JasperPrint> jprintList, HttpServletResponse response, String filename) throws IOException {
        ServletOutputStream outputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

            JRPdfExporter exporter = new JRPdfExporter();
            //Add the list as a Parameter
            exporter.setParameter(JRExporterParameter.JASPER_PRINT_LIST, jprintList);
            exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, byteArrayOutputStream);
            exporter.exportReport();

            String header = "inline;filename=\"" + filename + ".pdf\"";
            header = new String(header.getBytes("UTF8"), "ISO8859-1");
            response.setHeader("Content-disposition", header);
            response.setContentType("application/pdf;charset=UTF-8");

            response.getOutputStream().write(byteArrayOutputStream.toByteArray());
            response.getOutputStream().flush();
            response.getOutputStream().close();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (outputStream != null) {
                outputStream.close();
            }
        }
    }
//
//    public static void exportWord(JasperPrint jasperPrint, HttpServletResponse response, String name) throws IOException {
//        ServletOutputStream outputStream = null;
//        try {
//
//            String header = "inline;filename=\"" + name + ".docx\"";
//            header = new String(header.getBytes("UTF8"), "ISO8859-1");
//            response.setHeader("Content-disposition", header);
//
//            response.setContentType("aapplication/msword;charset=UTF-8");
//            response.setCharacterEncoding("UTF-8");
//
//            JRDocxExporter exporter = new JRDocxExporter();
//
//            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
//            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(response.getOutputStream()));
//
//            exporter.exportReport();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        } finally {
//            if (outputStream != null) {
//                outputStream.close();
//            }
//        }
//
//    }
//
//    public static void exportExcel(JasperPrint jasperPrint, HttpServletResponse response, String name) throws IOException {
//        ServletOutputStream outputStream = null;
//        try {
//
//            String header = "attachment;filename=\"" + name + ".xlsx\"";
//            header = new String(header.getBytes("UTF8"), "ISO8859-1");
//            response.setHeader("Content-disposition", header);
//            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
//            response.setCharacterEncoding("UTF-8");
//
//            outputStream = response.getOutputStream();
//
//            ByteArrayOutputStream os = new ByteArrayOutputStream();
//
//            JRXlsxExporter exporter = new JRXlsxExporter();
//            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
//            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outputStream));
//
//            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
//            configuration.setOnePagePerSheet(false);
//            configuration.setRemoveEmptySpaceBetweenRows(true);
//            configuration.setIgnoreGraphics(Boolean.FALSE);
//
//            exporter.setConfiguration(configuration);
//
//            exporter.exportReport();
//
//            outputStream.flush();
//            outputStream.close();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        } finally {
//            if (outputStream != null) {
//                outputStream.close();
//            }
//        }
//
//    }
//
//    public static void exportBase64(JasperPrint jasperPrint, HttpServletResponse response, String name) throws IOException {
//        ServletOutputStream outputStream = null;
//        try {
//            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
//
//            JasperExportManager.exportReportToPdfStream(jasperPrint, byteArrayOutputStream);
//
//            String encoded = Base64.getEncoder().encodeToString(byteArrayOutputStream.toByteArray());
//
////            fileData.setFileType("pdf");
////            fileData.setFileContent(encoded);
////            fileData.setFileName(name + AppUtils.toDateTimeString(new Timestamp(System.currentTimeMillis())) + ".pdf");
////            fileData.setCreatedDateStr(AppUtils.toDateTimeString(new Timestamp(System.currentTimeMillis())));
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        } finally {
//            if (outputStream != null) {
//                outputStream.close();
//            }
//        }
//    }
//
//    public static void exportBase64(JasperPrint jasperPrint, HttpServletResponse response, String name, FileDataViewModel fileData) throws IOException {
//        ServletOutputStream outputStream = null;
//        try {
//            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
//
//            JasperExportManager.exportReportToPdfStream(jasperPrint, byteArrayOutputStream);
//
//            String encoded = Base64.getEncoder().encodeToString(byteArrayOutputStream.toByteArray());
//
//            fileData.setFileType("pdf");
//            fileData.setFileContent(encoded);
//            fileData.setFileName(name + ".pdf");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        } finally {
//            if (outputStream != null) {
//                outputStream.close();
//            }
//        }
//    }
    //</editor-fold>
}
