package com.dev.report.utility;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperPrint;
import org.springframework.http.MediaType;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class ExportUtil {

    private static String headers;

    //<editor-fold default-state="collapsed" desc="Export To PDF">
    public static void exportPDF(JasperPrint jasperPrint, HttpServletResponse response, String fileName) throws IOException {
        ServletOutputStream outputStream = null;
        try {
            byte[] bytes = JasperExportManager.exportReportToPdf(jasperPrint);

            headers = "inline;filename=\"" + fileName + ".pdf\"";
            headers = new String(headers.getBytes("UTF8"), "ISO8859-1");
            response.setHeader("Content-disposition", headers);

            response.setContentType("application/pdf;charset=UTF-8");
            response.setCharacterEncoding("UTF-8");
            outputStream = response.getOutputStream();

            response.getOutputStream().write(bytes);
            response.getOutputStream().flush();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (outputStream != null) {
                outputStream.close();
            }
        }
    }
    //</editor-fold>

        public static void exportBase64(JasperPrint jasperPrint, HttpServletResponse response, String fileName) throws IOException {
        ServletOutputStream outputStream = null;
        try {
            byte[] bytes = JasperExportManager.exportReportToPdf(jasperPrint);
            String encoded = Base64.getEncoder().encodeToString(bytes);

            headers = "inline;filename=\"" + fileName + ".pdf\"";
            headers = new String(headers.getBytes("UTF8"), "ISO8859-1");
            response.setHeader("Content-disposition", headers);

            response.setCharacterEncoding(encoded);
            response.setContentType("pdf");
            outputStream = response.getOutputStream();

            response.getOutputStream().write(encoded.getBytes());
            response.getOutputStream().flush();
            //System.out.println(encoded);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (outputStream != null) {
                outputStream.close();
            }
        }
    }
}
