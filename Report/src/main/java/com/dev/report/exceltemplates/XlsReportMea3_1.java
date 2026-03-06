package com.dev.report.exceltemplates;

import com.dev.report.models.ServiceRequestStatistics;
import com.dev.report.models.list.DataReportModel;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.SneakyThrows;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.RegionUtil;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class XlsReportMea3_1 {
    private static final String FONT_NAME = "Sarabun";
    private static final String REPORT_HEADER = "reportHeader";
    private static final String COLUMN_HEADER = "columnHeader";

    private DataReportModel data;
    private XSSFWorkbook workbook;
    private XSSFSheet sheet;
    private XSSFCellStyle style;

    public XlsReportMea3_1(DataReportModel data, XSSFWorkbook workbook) {
        this.data = data;
        this.workbook = workbook;
    }

    private void createCell(Row row, int columnCount, Object valueOfCell, CellStyle style) {
        Cell cell = row.createCell(columnCount);
        if (valueOfCell instanceof Integer) {
            cell.setCellValue((Integer) valueOfCell);
        } else if (valueOfCell instanceof Long) {
            cell.setCellValue((Long) valueOfCell);
        } else if (valueOfCell instanceof String) {
            cell.setCellValue((String) valueOfCell);
        } else {
            cell.setCellValue((Boolean) valueOfCell);
        }
        cell.setCellStyle(style);
    }

    private void createCell0(Row row, int columnCount, Object valueOfCell, CellStyle style) {

        Cell cell = row.createCell(columnCount);
        if (valueOfCell instanceof Integer) {
            cell.setCellValue((Integer) valueOfCell);
        } else if (valueOfCell instanceof Long) {
            cell.setCellValue((Long) valueOfCell);
        } else if (valueOfCell instanceof String) {
            cell.setCellValue((String) valueOfCell);
        } else {
            cell.setCellValue((Boolean) valueOfCell);
        }
        cell.setCellStyle(style);
    }

    private void createCellHeader(Row row, int columnCount, Object valueOfCell, CellStyle style) {
        sheet.setColumnWidth(1, 10 * 256);
        sheet.setColumnWidth(2, 10 * 256);
        sheet.setColumnWidth(3, 12 * 256);
        sheet.setColumnWidth(4, 10 * 256);
        sheet.setColumnWidth(5, 23 * 256);
        sheet.setColumnWidth(6, 22 * 256);
        sheet.setColumnWidth(7, 10 * 256);
        sheet.setColumnWidth(8, 22 * 256);
        sheet.setColumnWidth(9, 10 * 256);
        sheet.setColumnWidth(10, 18 * 256);
        sheet.setColumnWidth(11, 10 * 256);
        Cell cell = row.createCell(columnCount);
        if (valueOfCell instanceof Integer) {
            cell.setCellValue((Integer) valueOfCell);
        } else if (valueOfCell instanceof Long) {
            cell.setCellValue((Long) valueOfCell);
        } else if (valueOfCell instanceof String) {
            cell.setCellValue((String) valueOfCell);
        } else {
            cell.setCellValue((Boolean) valueOfCell);
        }
        cell.setCellStyle(style);
    }

    private void writeReportHeader() {
        Map<String, CellStyle> styles = new HashMap<String, CellStyle>();
        var fromDate = data.getFromDate();
        var toDate = data.getToDate();
        sheet = workbook.createSheet("3.1 สถิติการขอใช้บริการ");

        XSSFFont reportHeaderFont = workbook.createFont();
        reportHeaderFont.setFontHeightInPoints((short) 16);
        reportHeaderFont.setBold(true);
        reportHeaderFont.setFontHeight(16);
        reportHeaderFont.setFontName(FONT_NAME);

        CellStyle style0 = workbook.createCellStyle();
        style0.setFont(reportHeaderFont);
        styles.put(REPORT_HEADER, style0);
        Row row1 = sheet.createRow(1);

        createCell0(row1, 3, "รายงานสถิติการขอใช้บริการ ตั้งแต่ปี " + fromDate + " ถึง " + toDate, style0);
        sheet.addMergedRegion(new CellRangeAddress(1, 1, 3, 6));
    }

    private void writeColumnHeader() {
        int rowCount = 0;
        int i = 0;
        int j = 1;
        Map<String, CellStyle> styles = new HashMap<String, CellStyle>();
        BorderStyle thin = BorderStyle.THIN;
        short grey50 = IndexedColors.GREY_50_PERCENT.getIndex();

        XSSFFont columnHeaderFont = workbook.createFont();
        columnHeaderFont.setFontHeightInPoints((short) 14);
        columnHeaderFont.setBold(true);
        columnHeaderFont.setFontHeight(14);
        columnHeaderFont.setFontName(FONT_NAME);

        CellStyle headerStyle = workbook.createCellStyle();
        headerStyle.setFont(columnHeaderFont);
        headerStyle.setFillForegroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        headerStyle.setAlignment(HorizontalAlignment.CENTER);
        headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        headerStyle.setBorderLeft(thin);
        headerStyle.setLeftBorderColor(grey50);
        headerStyle.setBorderTop(thin);
        headerStyle.setTopBorderColor(grey50);
        headerStyle.setBorderRight(thin);
        headerStyle.setRightBorderColor(grey50);
        headerStyle.setBorderBottom(thin);
        headerStyle.setBottomBorderColor(grey50);
        styles.put(COLUMN_HEADER, headerStyle);
        //style.setWrapText(true);

        Row row3 = sheet.createRow(3 + i);
        Row row4 = sheet.createRow(4 + i);

        sheet.addMergedRegion(new CellRangeAddress(3 + i, 4 + i, 0 + j, 0 + j));
        sheet.addMergedRegion(new CellRangeAddress(3 + i, 4 + i, 1 + j, 1 + j));
        sheet.addMergedRegion(new CellRangeAddress(3 + i, 4 + i, 2 + j, 2 + j));
        sheet.addMergedRegion(new CellRangeAddress(3 + i, 4 + i, 3 + j, 3 + j));
        sheet.addMergedRegion(new CellRangeAddress(3 + i, 4 + i, 4 + j, 4 + j));
        sheet.addMergedRegion(new CellRangeAddress(3 + i, 3 + i, 5 + j, 6 + j));
        sheet.addMergedRegion(new CellRangeAddress(3 + i, 3 + i, 7 + j, 8 + j));
        sheet.addMergedRegion(new CellRangeAddress(3 + i, 3 + i, 9 + j, 10 + j));

        CellRangeAddress region1 = new CellRangeAddress(3 + i, 4 + i, 0 + j, 0 + j);
        RegionUtil.setBorderLeft(thin, region1, sheet);
        RegionUtil.setBorderTop(thin, region1, sheet);
        RegionUtil.setBorderRight(thin, region1, sheet);
        RegionUtil.setBorderBottom(thin, region1, sheet);
        RegionUtil.setLeftBorderColor(grey50, region1, sheet);
        RegionUtil.setTopBorderColor(grey50, region1, sheet);
        RegionUtil.setRightBorderColor(grey50, region1, sheet);
        RegionUtil.setBottomBorderColor(grey50, region1, sheet);
        CellRangeAddress region2 = new CellRangeAddress(3 + i, 4 + i, 1 + j, 1 + j);
        RegionUtil.setBorderLeft(thin, region2, sheet);
        RegionUtil.setBorderTop(thin, region2, sheet);
        RegionUtil.setBorderRight(thin, region2, sheet);
        RegionUtil.setBorderBottom(thin, region2, sheet);
        RegionUtil.setLeftBorderColor(grey50, region2, sheet);
        RegionUtil.setTopBorderColor(grey50, region2, sheet);
        RegionUtil.setRightBorderColor(grey50, region2, sheet);
        RegionUtil.setBottomBorderColor(grey50, region2, sheet);
        CellRangeAddress region3 = new CellRangeAddress(3 + i, 4 + i, 2 + j, 2 + j);
        RegionUtil.setBorderLeft(thin, region3, sheet);
        RegionUtil.setBorderTop(thin, region3, sheet);
        RegionUtil.setBorderRight(thin, region3, sheet);
        RegionUtil.setBorderBottom(thin, region3, sheet);
        RegionUtil.setLeftBorderColor(grey50, region3, sheet);
        RegionUtil.setTopBorderColor(grey50, region3, sheet);
        RegionUtil.setRightBorderColor(grey50, region3, sheet);
        RegionUtil.setBottomBorderColor(grey50, region3, sheet);
        CellRangeAddress region4 = new CellRangeAddress(3 + i, 4 + i, 3 + j, 3 + j);
        RegionUtil.setBorderLeft(thin, region4, sheet);
        RegionUtil.setBorderTop(thin, region4, sheet);
        RegionUtil.setBorderRight(thin, region4, sheet);
        RegionUtil.setBorderBottom(thin, region4, sheet);
        RegionUtil.setLeftBorderColor(grey50, region4, sheet);
        RegionUtil.setTopBorderColor(grey50, region4, sheet);
        RegionUtil.setRightBorderColor(grey50, region4, sheet);
        RegionUtil.setBottomBorderColor(grey50, region4, sheet);
        CellRangeAddress region5 = new CellRangeAddress(3 + i, 4 + i, 4 + j, 4 + j);
        RegionUtil.setBorderLeft(thin, region5, sheet);
        RegionUtil.setBorderTop(thin, region5, sheet);
        RegionUtil.setBorderRight(thin, region5, sheet);
        RegionUtil.setBorderBottom(thin, region5, sheet);
        RegionUtil.setLeftBorderColor(grey50, region5, sheet);
        RegionUtil.setTopBorderColor(grey50, region5, sheet);
        RegionUtil.setRightBorderColor(grey50, region5, sheet);
        RegionUtil.setBottomBorderColor(grey50, region5, sheet);
        CellRangeAddress region6 = new CellRangeAddress(3 + i, 3 + i, 5 + j, 6 + j);
        RegionUtil.setBorderLeft(thin, region6, sheet);
        RegionUtil.setBorderTop(thin, region6, sheet);
        RegionUtil.setBorderRight(thin, region6, sheet);
        RegionUtil.setBorderBottom(thin, region6, sheet);
        RegionUtil.setLeftBorderColor(grey50, region6, sheet);
        RegionUtil.setTopBorderColor(grey50, region6, sheet);
        RegionUtil.setRightBorderColor(grey50, region6, sheet);
        RegionUtil.setBottomBorderColor(grey50, region6, sheet);
        CellRangeAddress region7 = new CellRangeAddress(3 + i, 3 + i, 7 + j, 8 + j);
        RegionUtil.setBorderLeft(thin, region7, sheet);
        RegionUtil.setBorderTop(thin, region7, sheet);
        RegionUtil.setBorderRight(thin, region7, sheet);
        RegionUtil.setBorderBottom(thin, region7, sheet);
        RegionUtil.setLeftBorderColor(grey50, region7, sheet);
        RegionUtil.setTopBorderColor(grey50, region7, sheet);
        RegionUtil.setRightBorderColor(grey50, region7, sheet);
        RegionUtil.setBottomBorderColor(grey50, region7, sheet);
        CellRangeAddress region8 = new CellRangeAddress(3 + i, 3 + i, 9 + j, 10 + j);
        RegionUtil.setBorderLeft(thin, region8, sheet);
        RegionUtil.setBorderTop(thin, region8, sheet);
        RegionUtil.setBorderRight(thin, region8, sheet);
        RegionUtil.setBorderBottom(thin, region8, sheet);
        RegionUtil.setLeftBorderColor(grey50, region8, sheet);
        RegionUtil.setTopBorderColor(grey50, region8, sheet);
        RegionUtil.setRightBorderColor(grey50, region8, sheet);
        RegionUtil.setBottomBorderColor(grey50, region8, sheet);
        //นำข้อความเข้าหัวตาราง
        createCellHeader(row3, 0 + j, "ปี", headerStyle);
        createCellHeader(row3, 1 + j, "เดือน", headerStyle);
        createCellHeader(row3, 2 + j, "รหัสฟข.", headerStyle);
        createCellHeader(row3, 3 + j, "ฟข.", headerStyle);
        createCellHeader(row3, 4 + j, "ประเภทบริการ", headerStyle);
        createCellHeader(row3, 5 + j, "บุคคลธรรมดา", headerStyle);
        createCellHeader(row4, 5 + j, "MEA e-Service", headerStyle);
        createCellHeader(row4, 6 + j, "SAP", headerStyle);
        createCellHeader(row3, 7 + j, "นิติบุคคล", headerStyle);
        createCellHeader(row4, 7 + j, "MEA e-Service", headerStyle);
        createCellHeader(row4, 8 + j, "SAP", headerStyle);
        createCellHeader(row3, 9 + j, "รวม", headerStyle);
        createCellHeader(row4, 9 + j, "e-Service", headerStyle);
        createCellHeader(row4, 10 + j, "SAP", headerStyle);
    }

    private void writeColumnHeader2() {
        int rowCount = 0;
        int i = 10;
        int j = 1;
        Map<String, CellStyle> styles = new HashMap<String, CellStyle>();
        BorderStyle thin = BorderStyle.THIN;
        short grey50 = IndexedColors.GREY_50_PERCENT.getIndex();

        XSSFFont columnHeaderFont = workbook.createFont();
        columnHeaderFont.setFontHeightInPoints((short) 14);
        columnHeaderFont.setBold(true);
        columnHeaderFont.setFontHeight(14);
        columnHeaderFont.setFontName(FONT_NAME);

        CellStyle headerStyle = workbook.createCellStyle();
        headerStyle.setFont(columnHeaderFont);
        headerStyle.setFillForegroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        headerStyle.setAlignment(HorizontalAlignment.CENTER);
        headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        headerStyle.setBorderLeft(thin);
        headerStyle.setLeftBorderColor(grey50);
        headerStyle.setBorderTop(thin);
        headerStyle.setTopBorderColor(grey50);
        headerStyle.setBorderRight(thin);
        headerStyle.setRightBorderColor(grey50);
        headerStyle.setBorderBottom(thin);
        headerStyle.setBottomBorderColor(grey50);
        styles.put(COLUMN_HEADER, headerStyle);
        //style.setWrapText(true);

        Row row3 = sheet.createRow(3 + i);
        Row row4 = sheet.createRow(4 + i);

        sheet.addMergedRegion(new CellRangeAddress(3 + i, 4 + i, 0 + j, 0 + j));
        sheet.addMergedRegion(new CellRangeAddress(3 + i, 4 + i, 1 + j, 1 + j));
        sheet.addMergedRegion(new CellRangeAddress(3 + i, 4 + i, 2 + j, 2 + j));
        sheet.addMergedRegion(new CellRangeAddress(3 + i, 4 + i, 3 + j, 3 + j));
        sheet.addMergedRegion(new CellRangeAddress(3 + i, 4 + i, 4 + j, 4 + j));
        sheet.addMergedRegion(new CellRangeAddress(3 + i, 3 + i, 5 + j, 6 + j));
        sheet.addMergedRegion(new CellRangeAddress(3 + i, 3 + i, 7 + j, 8 + j));
        sheet.addMergedRegion(new CellRangeAddress(3 + i, 3 + i, 9 + j, 10 + j));

        CellRangeAddress region1 = new CellRangeAddress(3 + i, 4 + i, 0 + j, 0 + j);
        RegionUtil.setBorderLeft(thin, region1, sheet);
        RegionUtil.setBorderTop(thin, region1, sheet);
        RegionUtil.setBorderRight(thin, region1, sheet);
        RegionUtil.setBorderBottom(thin, region1, sheet);
        RegionUtil.setLeftBorderColor(grey50, region1, sheet);
        RegionUtil.setTopBorderColor(grey50, region1, sheet);
        RegionUtil.setRightBorderColor(grey50, region1, sheet);
        RegionUtil.setBottomBorderColor(grey50, region1, sheet);
        CellRangeAddress region2 = new CellRangeAddress(3 + i, 4 + i, 1 + j, 1 + j);
        RegionUtil.setBorderLeft(thin, region2, sheet);
        RegionUtil.setBorderTop(thin, region2, sheet);
        RegionUtil.setBorderRight(thin, region2, sheet);
        RegionUtil.setBorderBottom(thin, region2, sheet);
        RegionUtil.setLeftBorderColor(grey50, region2, sheet);
        RegionUtil.setTopBorderColor(grey50, region2, sheet);
        RegionUtil.setRightBorderColor(grey50, region2, sheet);
        RegionUtil.setBottomBorderColor(grey50, region2, sheet);
        CellRangeAddress region3 = new CellRangeAddress(3 + i, 4 + i, 2 + j, 2 + j);
        RegionUtil.setBorderLeft(thin, region3, sheet);
        RegionUtil.setBorderTop(thin, region3, sheet);
        RegionUtil.setBorderRight(thin, region3, sheet);
        RegionUtil.setBorderBottom(thin, region3, sheet);
        RegionUtil.setLeftBorderColor(grey50, region3, sheet);
        RegionUtil.setTopBorderColor(grey50, region3, sheet);
        RegionUtil.setRightBorderColor(grey50, region3, sheet);
        RegionUtil.setBottomBorderColor(grey50, region3, sheet);
        CellRangeAddress region4 = new CellRangeAddress(3 + i, 4 + i, 3 + j, 3 + j);
        RegionUtil.setBorderLeft(thin, region4, sheet);
        RegionUtil.setBorderTop(thin, region4, sheet);
        RegionUtil.setBorderRight(thin, region4, sheet);
        RegionUtil.setBorderBottom(thin, region4, sheet);
        RegionUtil.setLeftBorderColor(grey50, region4, sheet);
        RegionUtil.setTopBorderColor(grey50, region4, sheet);
        RegionUtil.setRightBorderColor(grey50, region4, sheet);
        RegionUtil.setBottomBorderColor(grey50, region4, sheet);
        CellRangeAddress region5 = new CellRangeAddress(3 + i, 4 + i, 4 + j, 4 + j);
        RegionUtil.setBorderLeft(thin, region5, sheet);
        RegionUtil.setBorderTop(thin, region5, sheet);
        RegionUtil.setBorderRight(thin, region5, sheet);
        RegionUtil.setBorderBottom(thin, region5, sheet);
        RegionUtil.setLeftBorderColor(grey50, region5, sheet);
        RegionUtil.setTopBorderColor(grey50, region5, sheet);
        RegionUtil.setRightBorderColor(grey50, region5, sheet);
        RegionUtil.setBottomBorderColor(grey50, region5, sheet);
        CellRangeAddress region6 = new CellRangeAddress(3 + i, 3 + i, 5 + j, 6 + j);
        RegionUtil.setBorderLeft(thin, region6, sheet);
        RegionUtil.setBorderTop(thin, region6, sheet);
        RegionUtil.setBorderRight(thin, region6, sheet);
        RegionUtil.setBorderBottom(thin, region6, sheet);
        RegionUtil.setLeftBorderColor(grey50, region6, sheet);
        RegionUtil.setTopBorderColor(grey50, region6, sheet);
        RegionUtil.setRightBorderColor(grey50, region6, sheet);
        RegionUtil.setBottomBorderColor(grey50, region6, sheet);
        CellRangeAddress region7 = new CellRangeAddress(3 + i, 3 + i, 7 + j, 8 + j);
        RegionUtil.setBorderLeft(thin, region7, sheet);
        RegionUtil.setBorderTop(thin, region7, sheet);
        RegionUtil.setBorderRight(thin, region7, sheet);
        RegionUtil.setBorderBottom(thin, region7, sheet);
        RegionUtil.setLeftBorderColor(grey50, region7, sheet);
        RegionUtil.setTopBorderColor(grey50, region7, sheet);
        RegionUtil.setRightBorderColor(grey50, region7, sheet);
        RegionUtil.setBottomBorderColor(grey50, region7, sheet);
        CellRangeAddress region8 = new CellRangeAddress(3 + i, 3 + i, 9 + j, 10 + j);
        RegionUtil.setBorderLeft(thin, region8, sheet);
        RegionUtil.setBorderTop(thin, region8, sheet);
        RegionUtil.setBorderRight(thin, region8, sheet);
        RegionUtil.setBorderBottom(thin, region8, sheet);
        RegionUtil.setLeftBorderColor(grey50, region8, sheet);
        RegionUtil.setTopBorderColor(grey50, region8, sheet);
        RegionUtil.setRightBorderColor(grey50, region8, sheet);
        RegionUtil.setBottomBorderColor(grey50, region8, sheet);
        //นำข้อความเข้าหัวตาราง
        createCellHeader(row3, 0 + j, "ปี", headerStyle);
        createCellHeader(row3, 1 + j, "เดือน", headerStyle);
        createCellHeader(row3, 2 + j, "รหัสฟข.", headerStyle);
        createCellHeader(row3, 3 + j, "ฟข.", headerStyle);
        createCellHeader(row3, 4 + j, "ประเภทบริการ", headerStyle);
        createCellHeader(row3, 5 + j, "บุคคลธรรมดา", headerStyle);
        createCellHeader(row4, 5 + j, "MEA e-Service", headerStyle);
        createCellHeader(row4, 6 + j, "SAP", headerStyle);
        createCellHeader(row3, 7 + j, "นิติบุคคล", headerStyle);
        createCellHeader(row4, 7 + j, "MEA e-Service", headerStyle);
        createCellHeader(row4, 8 + j, "SAP", headerStyle);
        createCellHeader(row3, 9 + j, "รวม", headerStyle);
        createCellHeader(row4, 9 + j, "e-Service", headerStyle);
        createCellHeader(row4, 10 + j, "SAP", headerStyle);
    }

    private void writeDataList() throws Exception {
        int rowCount = 5;
        style = workbook.createCellStyle();
        XSSFFont font = workbook.createFont();
        font.setFontHeight(14);
        style.setFont(font);
        font.setFontName("Sarabun");
        for (ServiceRequestStatistics record : data.getServiceRequestStatistics()) {
            Row row = sheet.createRow(rowCount++);
            int columnCount = 1;
            createCell(row, columnCount++, record.getYear(), style);
            createCell(row, columnCount++, record.getMonth(), style);
            createCell(row, columnCount++, record.getCodeFkh(), style);
            createCell(row, columnCount++, record.getFkh(), style);
            createCell(row, columnCount++, record.getServiceType(), style);
            createCell(row, columnCount++, record.getIndividualMea(), style);
            createCell(row, columnCount++, record.getIndividualSap(), style);
            createCell(row, columnCount++, record.getJuristicPersonMea(), style);
            createCell(row, columnCount++, record.getJuristicPersonSap(), style);
            createCell(row, columnCount++, record.getTotalMea(), style);
            createCell(row, columnCount++, record.getTotalSap(), style);
        }
    }

    private void writeDataList2() throws Exception {
        int rowCount = 41;
        style = workbook.createCellStyle();
        XSSFFont font = workbook.createFont();
        font.setFontHeight(14);
        style.setFont(font);
        font.setFontName("Sarabun");
        for (ServiceRequestStatistics record : data.getServiceRequestStatistics()) {
            Row row = sheet.createRow(rowCount++);
            int columnCount = 1;
            createCell(row, columnCount++, record.getYear(), style);
            createCell(row, columnCount++, record.getMonth(), style);
            createCell(row, columnCount++, record.getCodeFkh(), style);
            createCell(row, columnCount++, record.getFkh(), style);
            createCell(row, columnCount++, record.getServiceType(), style);
            createCell(row, columnCount++, record.getIndividualMea(), style);
            createCell(row, columnCount++, record.getIndividualSap(), style);
            createCell(row, columnCount++, record.getJuristicPersonMea(), style);
            createCell(row, columnCount++, record.getJuristicPersonSap(), style);
            createCell(row, columnCount++, record.getTotalMea(), style);
            createCell(row, columnCount++, record.getTotalSap(), style);
        }
    }

    @SneakyThrows
    public void generateExcelFile(HttpServletResponse response, String fileName) {
        DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss");
        String currentDateTime = dateFormatter.format(new Date());

        String header = "attachment;filename=\"" + fileName + currentDateTime + ".xlsx\"";
        header = new String(header.getBytes("UTF8"), "ISO8859-1");
        response.setHeader("Content-disposition", header);
        //response.setContentType("application/json");
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("UTF-8");
        writeReportHeader();
        writeColumnHeader();
        writeDataList();
        writeColumnHeader2();
        //writeDataList2();

        ServletOutputStream outputStream = response.getOutputStream();

        workbook.write(outputStream);
        workbook.close();

        outputStream.flush();
        outputStream.close();
    }
}
