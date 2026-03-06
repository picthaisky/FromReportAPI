package com.dev.report.services;

import com.dev.report.models.EBillDataModel;
import com.dev.report.models.PaymentModel;
import com.dev.report.utility.BahtText;
import com.dev.report.utility.ExportUtil;
import jakarta.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class FormService implements IFormService {
    private HttpStatus httpStatus;

    @Value("${template.pathPrefix}")
    private String pathPrefix;

    @Value("${spring.thymeleaf.prefix}")
    private String prefix;

    @Override
    public ResponseEntity getFormMEA01(EBillDataModel data, HttpServletResponse response, String formatType) {
        try {
            String fileName = "แบบฟอร์มขอให้วางหลักประกันการใช้ไฟฟ้า";
            String logoPath = ResourceUtils.getFile(pathPrefix + "image/logo2MEA.png").getAbsolutePath();
            String filePath = ResourceUtils.getFile(pathPrefix + "templates/meaReport01.jrxml").getAbsolutePath();

            JRBeanCollectionDataSource jrBeanDataSource = new JRBeanCollectionDataSource(data.getReport01Lists());

            JasperReport jasperReport = JasperCompileManager.compileReport(filePath);

            Map<String, Object> parameters = new HashMap<String, Object>();

            //Set Data List
            parameters.put("filename", fileName);
            parameters.put("Logo", logoPath);
            parameters.put("refNo", data.getWebNum());
            parameters.put("contractAcc", data.getCa());
            parameters.put("meterNo", data.getInstallation());
            parameters.put("applicantName", data.getPartnerName());
            parameters.put("cusAddress", data.getPartnerAddr());
            parameters.put("premiseInstall", data.getPremiseAddr());
            parameters.put("serviceType", data.getNotiType());
            parameters.put("effectiveDate", data.getBillDate());
            parameters.put("notificationNo", data.getNotifNumRef());
            parameters.put("totalBathText", BahtText.getBahtTextByString(data.getLgAmount()).toString());
            parameters.put("lgAmount", data.getLgAmount());
            parameters.put("underValue", BahtText.getBahtTextByString(data.getLgAmount()).toString());
            parameters.put("maturityDate", data.getMaturityDate());
            parameters.put("requesterName", data.getRequesterName());
            parameters.put("requesterTaxID", data.getRequesterTaxID());
            parameters.put("lgDescription4", data.getLgDescription4());
            parameters.put("money01", data.getMoney01());
            parameters.put("money02", data.getMoney02());
            parameters.put("dateAt", data.getDateAt());
            parameters.put("meaArea", data.getMeaArea());
            parameters.put("tel01", data.getTel01());
            parameters.put("tel02", data.getTel02());

            parameters.put("dataSetReport1-01", jrBeanDataSource);

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, new JREmptyDataSource());

            if (formatType == "pdf") {
                ExportUtil.exportPDF(jasperPrint, response, fileName);
            } else if (formatType == "base64") {
                ExportUtil.exportBase64(jasperPrint, response, fileName);
            }
            System.out.println("Report Created...");
            return new ResponseEntity<>(HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity getFormMEAMajor(EBillDataModel data, HttpServletResponse response, String formatType) {
        try {
            String fileName = "ZISUCSF001_MAJOR";
            String logoPath = ResourceUtils.getFile(pathPrefix + "image/การไฟฟ้านครหลวง.png").getAbsolutePath();
            String filePath01 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_01.jrxml").getAbsolutePath();
            String filePath02 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_02.jrxml").getAbsolutePath();
            String filePath03 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_03.jrxml").getAbsolutePath();
            String filePath04 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_04.jrxml").getAbsolutePath();
            String filePath05 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_05.jrxml").getAbsolutePath();
            String filePath06 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_06.jrxml").getAbsolutePath();
            String filePath07 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_07.jrxml").getAbsolutePath();
            String filePath08 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_08.jrxml").getAbsolutePath();

            //JRBeanCollectionDataSource jrBeanDataSource = new JRBeanCollectionDataSource(data.getBillDataLists());
            JasperReport jasperReport01 = JasperCompileManager.compileReport(filePath01);
            JasperReport jasperReport02 = JasperCompileManager.compileReport(filePath02);
            JasperReport jasperReport03 = JasperCompileManager.compileReport(filePath03);
            JasperReport jasperReport04 = JasperCompileManager.compileReport(filePath04);
            JasperReport jasperReport05 = JasperCompileManager.compileReport(filePath05);
            JasperReport jasperReport06 = JasperCompileManager.compileReport(filePath06);
            JasperReport jasperReport07 = JasperCompileManager.compileReport(filePath07);
            JasperReport jasperReport08 = JasperCompileManager.compileReport(filePath08);

            Map<String, Object> parameters = new HashMap<String, Object>();

            //Set Data List
            parameters.put("fileName", fileName);
            parameters.put("Logo", logoPath);
            parameters.put("copyTxt", data.getCopyTxt());
            parameters.put("install02", data.getInstall02());
            parameters.put("contract", data.getContract());
            parameters.put("plant", data.getPlant());
            parameters.put("gvDate", data.getGvDate());
            parameters.put("gvMonth", data.getGvMonth());
            parameters.put("gvYear", data.getGvYear());
            parameters.put("meaAuth01", data.getMeaAuth01());
            parameters.put("meaAddr", data.getMeaAddr());
            parameters.put("bpName", data.getBpName());
            parameters.put("authPer01", data.getAuthPer01());
            parameters.put("bpAge", data.getBpAge());
            parameters.put("idNumber", data.getIdNumber());
            parameters.put("stdAddr", data.getStdAddr());
            parameters.put("meterSize", data.getMeterSize());
            parameters.put("meterTypr", data.getMeterTypr());
            parameters.put("serAddr01", data.getSerAddr01());
            parameters.put("serAddr02", data.getSerAddr02());
            parameters.put("tel", data.getTel());
            parameters.put("fax", data.getFax());
            parameters.put("gvIsoCode", data.getGvIsoCode());
            parameters.put("securityType", data.getSecurityType());
            parameters.put("securityAmount", data.getSecurityAmount());
            parameters.put("securitySpellingAmount", data.getSecuritySpellingAmount());
            //parameters.put("eBillServiceThData", jrBeanDataSource);

            JasperPrint jasperPrint01 = JasperFillManager.fillReport(jasperReport01, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint02 = JasperFillManager.fillReport(jasperReport02, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint03 = JasperFillManager.fillReport(jasperReport03, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint04 = JasperFillManager.fillReport(jasperReport04, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint05 = JasperFillManager.fillReport(jasperReport05, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint06 = JasperFillManager.fillReport(jasperReport06, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint07 = JasperFillManager.fillReport(jasperReport07, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint08 = JasperFillManager.fillReport(jasperReport08, parameters, new JREmptyDataSource());

            List Pages02 = jasperPrint02.getPages();
            List Pages03 = jasperPrint03.getPages();
            List Pages04 = jasperPrint04.getPages();
            List Pages05 = jasperPrint05.getPages();
            List Pages06 = jasperPrint06.getPages();
            List Pages07 = jasperPrint07.getPages();
            List Pages08 = jasperPrint08.getPages();

            for (int i = 0; i < Pages02.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages02.get(i);
                jasperPrint01.addPage(object);
            }

            for (int i = 0; i < Pages03.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages03.get(i);
                jasperPrint01.addPage(object);
            }

            for (int i = 0; i < Pages04.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages04.get(i);
                jasperPrint01.addPage(object);
            }

            for (int i = 0; i < Pages05.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages05.get(i);
                jasperPrint01.addPage(object);
            }

            for (int i = 0; i < Pages06.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages06.get(i);
                jasperPrint01.addPage(object);
            }

            for (int i = 0; i < Pages07.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages07.get(i);
                jasperPrint01.addPage(object);
            }

            for (int i = 0; i < Pages08.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages08.get(i);
                jasperPrint01.addPage(object);
            }
            if (formatType == "pdf") {
                ExportUtil.exportPDF(jasperPrint01, response, fileName);
            } else if (formatType == "base64") {
                ExportUtil.exportBase64(jasperPrint01, response, fileName);
            }
            System.out.println("Report Created...");
            httpStatus = HttpStatus.OK;
        } catch (Exception e) {
            e.printStackTrace();
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        }
        return new ResponseEntity<>(response, httpStatus);
    }

    @Override
    public ResponseEntity getFormMEAMinor(EBillDataModel data, HttpServletResponse response, String formatType) {
        try {
            String fileName = "ZISUCSF001_MINOR";
            String logoPath = ResourceUtils.getFile(pathPrefix + "image/การไฟฟ้านครหลวง.png").getAbsolutePath();
            String filePath01 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_01.jrxml").getAbsolutePath();
            String filePath02 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_02.jrxml").getAbsolutePath();
            String filePath03 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_03.jrxml").getAbsolutePath();
            String filePath04 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_04.jrxml").getAbsolutePath();
            String filePath05 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_05.jrxml").getAbsolutePath();
            String filePath06 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_06.jrxml").getAbsolutePath();
            String filePath07 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_07.jrxml").getAbsolutePath();

            JasperReport jasperReport01 = JasperCompileManager.compileReport(filePath01);
            JasperReport jasperReport02 = JasperCompileManager.compileReport(filePath02);
            JasperReport jasperReport03 = JasperCompileManager.compileReport(filePath03);
            JasperReport jasperReport04 = JasperCompileManager.compileReport(filePath04);
            JasperReport jasperReport05 = JasperCompileManager.compileReport(filePath05);
            JasperReport jasperReport06 = JasperCompileManager.compileReport(filePath06);
            JasperReport jasperReport07 = JasperCompileManager.compileReport(filePath07);

            Map<String, Object> parameters = new HashMap<String, Object>();

            //Set Data List
            parameters.put("fileName", fileName);
            parameters.put("Logo", logoPath);
            parameters.put("copyTxt", data.getCopyTxt());
            parameters.put("install02", data.getInstall02());
            parameters.put("contract", data.getContract());
            parameters.put("plant", data.getPlant());
            parameters.put("gvDate", data.getGvDate());
            parameters.put("gvMonth", data.getGvMonth());
            parameters.put("gvYear", data.getGvYear());
            parameters.put("meaAuth01", data.getMeaAuth01());
            parameters.put("meaAddr", data.getMeaAddr());
            parameters.put("bpName", data.getBpName());
            parameters.put("authPer01", data.getAuthPer01());
            parameters.put("bpAge", data.getBpAge());
            parameters.put("idNumber", data.getIdNumber());
            parameters.put("stdAddr", data.getStdAddr());
            parameters.put("meterSize", data.getMeterSize());
            parameters.put("meterTypr", data.getMeterTypr());
            parameters.put("serAddr01", data.getSerAddr01());
            parameters.put("serAddr02", data.getSerAddr02());
            parameters.put("tel", data.getTel());
            parameters.put("fax", data.getFax());
            parameters.put("gvIsoCode", data.getGvIsoCode());
            parameters.put("securityType", data.getSecurityType());
            parameters.put("securityAmount", data.getSecurityAmount());
            parameters.put("securitySpellingAmount", data.getSecuritySpellingAmount());
            //parameters.put("eBillServiceThData", jrBeanDataSource);

            JasperPrint jasperPrint01 = JasperFillManager.fillReport(jasperReport01, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint02 = JasperFillManager.fillReport(jasperReport02, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint03 = JasperFillManager.fillReport(jasperReport03, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint04 = JasperFillManager.fillReport(jasperReport04, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint05 = JasperFillManager.fillReport(jasperReport05, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint06 = JasperFillManager.fillReport(jasperReport06, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint07 = JasperFillManager.fillReport(jasperReport07, parameters, new JREmptyDataSource());

            List Pages02 = jasperPrint02.getPages();
            List Pages03 = jasperPrint03.getPages();
            List Pages04 = jasperPrint04.getPages();
            List Pages05 = jasperPrint05.getPages();
            List Pages06 = jasperPrint06.getPages();
            List Pages07 = jasperPrint07.getPages();

            for (int i = 0; i < Pages02.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages02.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages03.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages03.get(i);
                jasperPrint01.addPage(object);
            }

            for (int i = 0; i < Pages04.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages04.get(i);
                jasperPrint01.addPage(object);
            }

            for (int i = 0; i < Pages05.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages05.get(i);
                jasperPrint01.addPage(object);
            }

            for (int i = 0; i < Pages06.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages06.get(i);
                jasperPrint01.addPage(object);
            }

            for (int i = 0; i < Pages07.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages07.get(i);
                jasperPrint01.addPage(object);
            }
            if (formatType == "pdf") {
                ExportUtil.exportPDF(jasperPrint01, response, fileName);
            } else if (formatType == "base64") {
                ExportUtil.exportBase64(jasperPrint01, response, fileName);
            }
            System.out.println("Report Created...");
            httpStatus = HttpStatus.OK;
        } catch (Exception e) {
            e.printStackTrace();
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        }
        return new ResponseEntity<>(response, httpStatus);
    }

    @Override
    public ResponseEntity getFormMEAMinorMajor(EBillDataModel data, HttpServletResponse response, String formatType) {
        try {
            String fileName = "ZISUCSF001_MINOR_MAJOR";
            String logoPath = ResourceUtils.getFile(pathPrefix + "image/การไฟฟ้านครหลวง.png").getAbsolutePath();
            String filePath01 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_01.jrxml").getAbsolutePath();
            String filePath02 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_02.jrxml").getAbsolutePath();
            String filePath03 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_03.jrxml").getAbsolutePath();
            String filePath04 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_04.jrxml").getAbsolutePath();
            String filePath05 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_05.jrxml").getAbsolutePath();
            String filePath06 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_06.jrxml").getAbsolutePath();
            String filePath07 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_07.jrxml").getAbsolutePath();

            String filePath08 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_01.jrxml").getAbsolutePath();
            String filePath09 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_02.jrxml").getAbsolutePath();
            String filePath10 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_03.jrxml").getAbsolutePath();
            String filePath11 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_04.jrxml").getAbsolutePath();
            String filePath12 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_05.jrxml").getAbsolutePath();
            String filePath13 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_06.jrxml").getAbsolutePath();
            String filePath14 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_07.jrxml").getAbsolutePath();
            String filePath15 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_08.jrxml").getAbsolutePath();

            JasperReport jasperReport01 = JasperCompileManager.compileReport(filePath01);
            JasperReport jasperReport02 = JasperCompileManager.compileReport(filePath02);
            JasperReport jasperReport03 = JasperCompileManager.compileReport(filePath03);
            JasperReport jasperReport04 = JasperCompileManager.compileReport(filePath04);
            JasperReport jasperReport05 = JasperCompileManager.compileReport(filePath05);
            JasperReport jasperReport06 = JasperCompileManager.compileReport(filePath06);
            JasperReport jasperReport07 = JasperCompileManager.compileReport(filePath07);

            JasperReport jasperReport08 = JasperCompileManager.compileReport(filePath08);
            JasperReport jasperReport09 = JasperCompileManager.compileReport(filePath09);
            JasperReport jasperReport10 = JasperCompileManager.compileReport(filePath10);
            JasperReport jasperReport11 = JasperCompileManager.compileReport(filePath11);
            JasperReport jasperReport12 = JasperCompileManager.compileReport(filePath12);
            JasperReport jasperReport13 = JasperCompileManager.compileReport(filePath13);
            JasperReport jasperReport14 = JasperCompileManager.compileReport(filePath14);
            JasperReport jasperReport15 = JasperCompileManager.compileReport(filePath15);

            Map<String, Object> parameters = new HashMap<String, Object>();

            //Set Data List
            parameters.put("fileName", fileName);
            parameters.put("Logo", logoPath);
            parameters.put("copyTxt", data.getCopyTxt());
            parameters.put("install02", data.getInstall02());
            parameters.put("contract", data.getContract());
            parameters.put("plant", data.getPlant());
            parameters.put("gvDate", data.getGvDate());
            parameters.put("gvMonth", data.getGvMonth());
            parameters.put("gvYear", data.getGvYear());
            parameters.put("meaAuth01", data.getMeaAuth01());
            parameters.put("meaAddr", data.getMeaAddr());
            parameters.put("bpName", data.getBpName());
            parameters.put("authPer01", data.getAuthPer01());
            parameters.put("bpAge", data.getBpAge());
            parameters.put("idNumber", data.getIdNumber());
            parameters.put("stdAddr", data.getStdAddr());
            parameters.put("meterSize", data.getMeterSize());
            parameters.put("meterTypr", data.getMeterTypr());
            parameters.put("serAddr01", data.getSerAddr01());
            parameters.put("serAddr02", data.getSerAddr02());
            parameters.put("tel", data.getTel());
            parameters.put("fax", data.getFax());
            parameters.put("gvIsoCode", data.getGvIsoCode());
            parameters.put("securityType", data.getSecurityType());
            parameters.put("securityAmount", data.getSecurityAmount());
            parameters.put("securitySpellingAmount", data.getSecuritySpellingAmount());

            JasperPrint jasperPrint01 = JasperFillManager.fillReport(jasperReport01, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint02 = JasperFillManager.fillReport(jasperReport02, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint03 = JasperFillManager.fillReport(jasperReport03, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint04 = JasperFillManager.fillReport(jasperReport04, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint05 = JasperFillManager.fillReport(jasperReport05, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint06 = JasperFillManager.fillReport(jasperReport06, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint07 = JasperFillManager.fillReport(jasperReport07, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint08 = JasperFillManager.fillReport(jasperReport08, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint09 = JasperFillManager.fillReport(jasperReport09, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint10 = JasperFillManager.fillReport(jasperReport10, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint11 = JasperFillManager.fillReport(jasperReport11, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint12 = JasperFillManager.fillReport(jasperReport12, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint13 = JasperFillManager.fillReport(jasperReport13, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint14 = JasperFillManager.fillReport(jasperReport14, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint15 = JasperFillManager.fillReport(jasperReport15, parameters, new JREmptyDataSource());

            List Pages02 = jasperPrint02.getPages();
            List Pages03 = jasperPrint03.getPages();
            List Pages04 = jasperPrint04.getPages();
            List Pages05 = jasperPrint05.getPages();
            List Pages06 = jasperPrint06.getPages();
            List Pages07 = jasperPrint07.getPages();
            List Pages08 = jasperPrint08.getPages();
            List Pages09 = jasperPrint09.getPages();
            List Pages10 = jasperPrint10.getPages();
            List Pages11 = jasperPrint11.getPages();
            List Pages12 = jasperPrint12.getPages();
            List Pages13 = jasperPrint13.getPages();
            List Pages14 = jasperPrint14.getPages();
            List Pages15 = jasperPrint15.getPages();

            for (int i = 0; i < Pages02.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages02.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages03.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages03.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages04.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages04.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages05.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages05.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages06.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages06.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages07.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages07.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages08.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages08.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages09.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages09.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages10.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages10.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages11.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages11.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages12.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages12.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages13.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages13.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages14.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages14.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages15.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages15.get(i);
                jasperPrint01.addPage(object);
            }

            if (formatType == "pdf") {
                ExportUtil.exportPDF(jasperPrint01, response, fileName);
            } else if (formatType == "base64") {
                ExportUtil.exportBase64(jasperPrint01, response, fileName);
            }
            System.out.println("Report Created...");
            httpStatus = HttpStatus.OK;

        }catch (Exception e) {
            e.printStackTrace();
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        }
        return new ResponseEntity<>(response, httpStatus);
    }

    @Override
    public ResponseEntity getFormMEAMiMaEvNew2(EBillDataModel data, HttpServletResponse response, String formatType) {
        try {
            String fileName = "ZISUCSF001_MINOR_MAJOR_EV_NEW2";
            String logoPath = ResourceUtils.getFile(pathPrefix + "image/การไฟฟ้านครหลวง.png").getAbsolutePath();
            String filePath01 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_01.jrxml").getAbsolutePath();
            String filePath02 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_02.jrxml").getAbsolutePath();
            String filePath03 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_03.jrxml").getAbsolutePath();
            String filePath04 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_04.jrxml").getAbsolutePath();
            String filePath05 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_05.jrxml").getAbsolutePath();
            String filePath06 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_06.jrxml").getAbsolutePath();
            String filePath07 = ResourceUtils.getFile(pathPrefix + "templates/meaReport03_07.jrxml").getAbsolutePath();

            String filePath08 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_01.jrxml").getAbsolutePath();
            String filePath09 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_02.jrxml").getAbsolutePath();
            String filePath10 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_03.jrxml").getAbsolutePath();
            String filePath11 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_04.jrxml").getAbsolutePath();
            String filePath12 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_05.jrxml").getAbsolutePath();
            String filePath13 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_06.jrxml").getAbsolutePath();
            String filePath14 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_07.jrxml").getAbsolutePath();
            String filePath15 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_08.jrxml").getAbsolutePath();

            String filePath16 = ResourceUtils.getFile(pathPrefix + "templates/meaReport04_01.jrxml").getAbsolutePath();
            String filePath17 = ResourceUtils.getFile(pathPrefix + "templates/meaReport04_02.jrxml").getAbsolutePath();
            String filePath18 = ResourceUtils.getFile(pathPrefix + "templates/meaReport04_03.jrxml").getAbsolutePath();

            JasperReport jasperReport01 = JasperCompileManager.compileReport(filePath01);
            JasperReport jasperReport02 = JasperCompileManager.compileReport(filePath02);
            JasperReport jasperReport03 = JasperCompileManager.compileReport(filePath03);
            JasperReport jasperReport04 = JasperCompileManager.compileReport(filePath04);
            JasperReport jasperReport05 = JasperCompileManager.compileReport(filePath05);
            JasperReport jasperReport06 = JasperCompileManager.compileReport(filePath06);
            JasperReport jasperReport07 = JasperCompileManager.compileReport(filePath07);

            JasperReport jasperReport08 = JasperCompileManager.compileReport(filePath08);
            JasperReport jasperReport09 = JasperCompileManager.compileReport(filePath09);
            JasperReport jasperReport10 = JasperCompileManager.compileReport(filePath10);
            JasperReport jasperReport11 = JasperCompileManager.compileReport(filePath11);
            JasperReport jasperReport12 = JasperCompileManager.compileReport(filePath12);
            JasperReport jasperReport13 = JasperCompileManager.compileReport(filePath13);
            JasperReport jasperReport14 = JasperCompileManager.compileReport(filePath14);
            JasperReport jasperReport15 = JasperCompileManager.compileReport(filePath15);

            JasperReport jasperReport16 = JasperCompileManager.compileReport(filePath16);
            JasperReport jasperReport17 = JasperCompileManager.compileReport(filePath17);
            JasperReport jasperReport18 = JasperCompileManager.compileReport(filePath18);

            Map<String, Object> parameters = new HashMap<String, Object>();

            //Set Data List
            parameters.put("fileName", fileName);
            parameters.put("Logo", logoPath);
            parameters.put("copyTxt", data.getCopyTxt());
            parameters.put("install02", data.getInstall02());
            parameters.put("contract", data.getContract());
            parameters.put("plant", data.getPlant());
            parameters.put("gvDate", data.getGvDate());
            parameters.put("gvMonth", data.getGvMonth());
            parameters.put("gvYear", data.getGvYear());
            parameters.put("meaAuth01", data.getMeaAuth01());
            parameters.put("meaAddr", data.getMeaAddr());
            parameters.put("bpName", data.getBpName());
            parameters.put("authPer01", data.getAuthPer01());
            parameters.put("bpAge", data.getBpAge());
            parameters.put("idNumber", data.getIdNumber());
            parameters.put("stdAddr", data.getStdAddr());
            parameters.put("meterSize", data.getMeterSize());
            parameters.put("meterTypr", data.getMeterTypr());
            parameters.put("serAddr01", data.getSerAddr01());
            parameters.put("serAddr02", data.getSerAddr02());
            parameters.put("tel", data.getTel());
            parameters.put("fax", data.getFax());
            parameters.put("gvIsoCode", data.getGvIsoCode());
            parameters.put("securityType", data.getSecurityType());
            parameters.put("securityAmount", data.getSecurityAmount());
            parameters.put("securitySpellingAmount", data.getSecuritySpellingAmount());

            parameters.put("copyTxtEv", data.getCopyTxtEv());
            parameters.put("installEv1", data.getInstallEv1());
            parameters.put("dateEv1", data.getDateEv1());
            parameters.put("monthEv1", data.getMonthEv1());
            parameters.put("yearEv1", data.getYearEv1());
            parameters.put("meaAuthEv01", data.getMeaAuthEv01());
            parameters.put("bpNameEv1", data.getBpNameEv1());
            parameters.put("stdAddrEv", data.getStdAddrEv());
            parameters.put("authPer02Ev2", data.getAuthPer02Ev2());
            parameters.put("bpNameEv2", data.getBpNameEv2());
            parameters.put("meaAuth02Ev2", data.getMeaAuth02Ev2());

            JasperPrint jasperPrint01 = JasperFillManager.fillReport(jasperReport01, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint02 = JasperFillManager.fillReport(jasperReport02, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint03 = JasperFillManager.fillReport(jasperReport03, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint04 = JasperFillManager.fillReport(jasperReport04, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint05 = JasperFillManager.fillReport(jasperReport05, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint06 = JasperFillManager.fillReport(jasperReport06, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint07 = JasperFillManager.fillReport(jasperReport07, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint08 = JasperFillManager.fillReport(jasperReport08, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint09 = JasperFillManager.fillReport(jasperReport09, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint10 = JasperFillManager.fillReport(jasperReport10, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint11 = JasperFillManager.fillReport(jasperReport11, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint12 = JasperFillManager.fillReport(jasperReport12, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint13 = JasperFillManager.fillReport(jasperReport13, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint14 = JasperFillManager.fillReport(jasperReport14, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint15 = JasperFillManager.fillReport(jasperReport15, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint16 = JasperFillManager.fillReport(jasperReport16, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint17 = JasperFillManager.fillReport(jasperReport17, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint18 = JasperFillManager.fillReport(jasperReport18, parameters, new JREmptyDataSource());

            List Pages02 = jasperPrint02.getPages();
            List Pages03 = jasperPrint03.getPages();
            List Pages04 = jasperPrint04.getPages();
            List Pages05 = jasperPrint05.getPages();
            List Pages06 = jasperPrint06.getPages();
            List Pages07 = jasperPrint07.getPages();
            List Pages08 = jasperPrint08.getPages();
            List Pages09 = jasperPrint09.getPages();
            List Pages10 = jasperPrint10.getPages();
            List Pages11 = jasperPrint11.getPages();
            List Pages12 = jasperPrint12.getPages();
            List Pages13 = jasperPrint13.getPages();
            List Pages14 = jasperPrint14.getPages();
            List Pages15 = jasperPrint15.getPages();
            List Pages16 = jasperPrint16.getPages();
            List Pages17 = jasperPrint17.getPages();
            List Pages18 = jasperPrint18.getPages();

            for (int i = 0; i < Pages02.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages02.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages03.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages03.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages04.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages04.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages05.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages05.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages06.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages06.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages07.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages07.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages08.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages08.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages09.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages09.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages10.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages10.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages11.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages11.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages12.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages12.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages13.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages13.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages14.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages14.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages15.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages15.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages16.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages16.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages17.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages17.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages18.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages18.get(i);
                jasperPrint01.addPage(object);
            }

            if (formatType == "pdf") {
                ExportUtil.exportPDF(jasperPrint01, response, fileName);
            } else if (formatType == "base64") {
                ExportUtil.exportBase64(jasperPrint01, response, fileName);
            }
            System.out.println("Report Created...");
            httpStatus = HttpStatus.OK;

        }catch (Exception e) {
            e.printStackTrace();
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        }
        return new ResponseEntity<>(response, httpStatus);
    }

    @Override
    public ResponseEntity getFormMEAMaCustEvNew2(EBillDataModel data, HttpServletResponse response, String formatType) {
        try {
            String fileName = "ZISUCSF001_MAJOR_CUST_EV_NEW2";
            String logoPath = ResourceUtils.getFile(pathPrefix + "image/การไฟฟ้านครหลวง.png").getAbsolutePath();
            String filePath01 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_01.jrxml").getAbsolutePath();
            String filePath02 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_02.jrxml").getAbsolutePath();
            String filePath03 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_03.jrxml").getAbsolutePath();
            String filePath04 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_04.jrxml").getAbsolutePath();
            String filePath05 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_05.jrxml").getAbsolutePath();
            String filePath06 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_06.jrxml").getAbsolutePath();
            String filePath07 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_07.jrxml").getAbsolutePath();
            String filePath08 = ResourceUtils.getFile(pathPrefix + "templates/meaReport02_08.jrxml").getAbsolutePath();

            String filePath09 = ResourceUtils.getFile(pathPrefix + "templates/meaReport04_01.jrxml").getAbsolutePath();
            String filePath10 = ResourceUtils.getFile(pathPrefix + "templates/meaReport04_02.jrxml").getAbsolutePath();
            String filePath11 = ResourceUtils.getFile(pathPrefix + "templates/meaReport04_03.jrxml").getAbsolutePath();

            JasperReport jasperReport01 = JasperCompileManager.compileReport(filePath01);
            JasperReport jasperReport02 = JasperCompileManager.compileReport(filePath02);
            JasperReport jasperReport03 = JasperCompileManager.compileReport(filePath03);
            JasperReport jasperReport04 = JasperCompileManager.compileReport(filePath04);
            JasperReport jasperReport05 = JasperCompileManager.compileReport(filePath05);
            JasperReport jasperReport06 = JasperCompileManager.compileReport(filePath06);
            JasperReport jasperReport07 = JasperCompileManager.compileReport(filePath07);
            JasperReport jasperReport08 = JasperCompileManager.compileReport(filePath08);
            JasperReport jasperReport09 = JasperCompileManager.compileReport(filePath09);
            JasperReport jasperReport10 = JasperCompileManager.compileReport(filePath10);
            JasperReport jasperReport11 = JasperCompileManager.compileReport(filePath11);

            Map<String, Object> parameters = new HashMap<String, Object>();

            //Set Data List
            parameters.put("fileName", fileName);
            parameters.put("Logo", logoPath);
            parameters.put("copyTxt", data.getCopyTxt());
            parameters.put("install02", data.getInstall02());
            parameters.put("contract", data.getContract());
            parameters.put("plant", data.getPlant());
            parameters.put("gvDate", data.getGvDate());
            parameters.put("gvMonth", data.getGvMonth());
            parameters.put("gvYear", data.getGvYear());
            parameters.put("meaAuth01", data.getMeaAuth01());
            parameters.put("meaAddr", data.getMeaAddr());
            parameters.put("bpName", data.getBpName());
            parameters.put("authPer01", data.getAuthPer01());
            parameters.put("bpAge", data.getBpAge());
            parameters.put("idNumber", data.getIdNumber());
            parameters.put("stdAddr", data.getStdAddr());
            parameters.put("meterSize", data.getMeterSize());
            parameters.put("meterTypr", data.getMeterTypr());
            parameters.put("serAddr01", data.getSerAddr01());
            parameters.put("serAddr02", data.getSerAddr02());
            parameters.put("tel", data.getTel());
            parameters.put("fax", data.getFax());
            parameters.put("gvIsoCode", data.getGvIsoCode());
            parameters.put("securityType", data.getSecurityType());
            parameters.put("securityAmount", data.getSecurityAmount());
            parameters.put("securitySpellingAmount", data.getSecuritySpellingAmount());

            parameters.put("copyTxtEv", data.getCopyTxtEv());
            parameters.put("installEv1", data.getInstallEv1());
            parameters.put("dateEv1", data.getDateEv1());
            parameters.put("monthEv1", data.getMonthEv1());
            parameters.put("yearEv1", data.getYearEv1());
            parameters.put("meaAuthEv01", data.getMeaAuthEv01());
            parameters.put("bpNameEv1", data.getBpNameEv1());
            parameters.put("stdAddrEv", data.getStdAddrEv());
            parameters.put("authPer02Ev2", data.getAuthPer02Ev2());
            parameters.put("bpNameEv2", data.getBpNameEv2());
            parameters.put("meaAuth02Ev2", data.getMeaAuth02Ev2());

            JasperPrint jasperPrint01 = JasperFillManager.fillReport(jasperReport01, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint02 = JasperFillManager.fillReport(jasperReport02, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint03 = JasperFillManager.fillReport(jasperReport03, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint04 = JasperFillManager.fillReport(jasperReport04, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint05 = JasperFillManager.fillReport(jasperReport05, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint06 = JasperFillManager.fillReport(jasperReport06, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint07 = JasperFillManager.fillReport(jasperReport07, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint08 = JasperFillManager.fillReport(jasperReport08, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint09 = JasperFillManager.fillReport(jasperReport09, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint10 = JasperFillManager.fillReport(jasperReport10, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint11 = JasperFillManager.fillReport(jasperReport11, parameters, new JREmptyDataSource());

            List Pages02 = jasperPrint02.getPages();
            List Pages03 = jasperPrint03.getPages();
            List Pages04 = jasperPrint04.getPages();
            List Pages05 = jasperPrint05.getPages();
            List Pages06 = jasperPrint06.getPages();
            List Pages07 = jasperPrint07.getPages();
            List Pages08 = jasperPrint08.getPages();
            List Pages09 = jasperPrint09.getPages();
            List Pages10 = jasperPrint10.getPages();
            List Pages11 = jasperPrint11.getPages();

            for (int i = 0; i < Pages02.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages02.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages03.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages03.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages04.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages04.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages05.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages05.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages06.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages06.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages07.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages07.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages08.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages08.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages09.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages09.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages10.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages10.get(i);
                jasperPrint01.addPage(object);
            }
            for (int i = 0; i < Pages11.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages11.get(i);
                jasperPrint01.addPage(object);
            }

            if (formatType == "pdf") {
                ExportUtil.exportPDF(jasperPrint01, response, fileName);
            } else if (formatType == "base64") {
                ExportUtil.exportBase64(jasperPrint01, response, fileName);
            }
            System.out.println("Report Created...");
            httpStatus = HttpStatus.OK;

        }catch (Exception e) {
            e.printStackTrace();
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        }
        return new ResponseEntity<>(response, httpStatus);
    }

    @Override
    public ResponseEntity getFormMEA04(EBillDataModel data, HttpServletResponse response, String formatType) {
        try {
            String fileName = "ZISUCSF001 EV Low priority_EV";
            String logoPath = ResourceUtils.getFile(pathPrefix + "image/การไฟฟ้านครหลวง.png").getAbsolutePath();
            String filePath01 = ResourceUtils.getFile(pathPrefix + "templates/meaReport04_01.jrxml").getAbsolutePath();
            String filePath02 = ResourceUtils.getFile(pathPrefix + "templates/meaReport04_02.jrxml").getAbsolutePath();
            String filePath03 = ResourceUtils.getFile(pathPrefix + "templates/meaReport04_03.jrxml").getAbsolutePath();

            JRBeanCollectionDataSource jrBeanDataSource1 = new JRBeanCollectionDataSource(data.getReport04Lists());

            JasperReport jasperReport01 = JasperCompileManager.compileReport(filePath01);
            JasperReport jasperReport02 = JasperCompileManager.compileReport(filePath02);
            JasperReport jasperReport03 = JasperCompileManager.compileReport(filePath03);

            Map<String, Object> parameters = new HashMap<String, Object>();

            //Set Data List
            parameters.put("fileName", fileName);
            parameters.put("Logo", logoPath);
            parameters.put("copyTxtEv", data.getCopyTxtEv());
            parameters.put("installEv1", data.getInstallEv1());
            parameters.put("dateEv1", data.getDateEv1());
            parameters.put("monthEv1", data.getMonthEv1());
            parameters.put("yearEv1", data.getYearEv1());
            parameters.put("meaAuthEv01", data.getMeaAuthEv01());
            parameters.put("bpNameEv1", data.getBpNameEv1());
            parameters.put("stdAddrEv", data.getStdAddrEv());
            parameters.put("authPer02Ev2", data.getAuthPer02Ev2());
            parameters.put("bpNameEv2", data.getBpNameEv2());
            parameters.put("meaAuth02Ev2", data.getMeaAuth02Ev2());

            JasperPrint jasperPrint01 = JasperFillManager.fillReport(jasperReport01, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint02 = JasperFillManager.fillReport(jasperReport02, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint03 = JasperFillManager.fillReport(jasperReport03, parameters, new JREmptyDataSource());

            List Pages02 = jasperPrint02.getPages();
            List Pages03 = jasperPrint03.getPages();

            for (int i = 0; i < Pages02.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages02.get(i);
                jasperPrint01.addPage(object);
            }

            for (int i = 0; i < Pages03.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages03.get(i);
                jasperPrint01.addPage(object);
            }
            if (formatType == "pdf") {
                ExportUtil.exportPDF(jasperPrint01, response, fileName);
            } else if (formatType == "base64") {
                ExportUtil.exportBase64(jasperPrint01, response, fileName);
            }
            System.out.println("Report Created...");
            httpStatus = HttpStatus.OK;
        } catch (Exception e) {
            e.printStackTrace();
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        }
        return new ResponseEntity<>(response, httpStatus);
    }

    @Override
    public ResponseEntity getFormMEA05(EBillDataModel data, HttpServletResponse response, String formatType) {
        try {
            String fileName = "bill-InvoiceForUsingElectricity";
            String logoPath = ResourceUtils.getFile(pathPrefix + "image/logo2MEA.png").getAbsolutePath();
            String filePath = ResourceUtils.getFile(pathPrefix + "templates/meaReport05_Tha.jrxml").getAbsolutePath();

            JRBeanCollectionDataSource jrBeanDataSource = new JRBeanCollectionDataSource(data.getEtServiceInvItems());

            JasperReport jasperReport = JasperCompileManager.compileReport(filePath);

            Map<String, Object> parameters = new HashMap<String, Object>();

            //Set Data List
            parameters.put("fileName", fileName);
            parameters.put("Logo", logoPath);
            parameters.put("meaAddress", data.getMeaAddress());
            parameters.put("billDate", data.getBillDate());
            parameters.put("notifNumRef", data.getNotifNumRef());
            parameters.put("installation", data.getInstallation());
            parameters.put("billNum", data.getBillNum());
            parameters.put("ca", data.getCa());
            parameters.put("partnerName", data.getPartnerName());
            parameters.put("partnerAddr", data.getPartnerAddr());
            parameters.put("premiseAddr", data.getPremiseAddr());
            parameters.put("noTiTypeTh", data.getNotiTypeTh());
            parameters.put("totalAmountExVat", data.getTotalAmountExVat());
            parameters.put("totalVatAmt", data.getTotalVatAmt());
            parameters.put("totalAmount", data.getTotalAmount());
            parameters.put("totalBathText", BahtText.getBahtTextByString(data.getTotalAmount().toString()));
            parameters.put("meaDistrict", data.getMeaDistrict());
            parameters.put("meaDistAddress", data.getMeaDistAddress());
            parameters.put("meaDistTel", data.getMeaDistTel());
            parameters.put("meaDistFax", data.getMeaDistFax());
            parameters.put("barCode", data.getBarCode());
            parameters.put("qrCode", data.getQrCode());
            parameters.put("eBillServiceThData", jrBeanDataSource);

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, new JREmptyDataSource());

            if (formatType == "pdf") {
                ExportUtil.exportPDF(jasperPrint, response, fileName);
            } else if (formatType == "base64") {
                ExportUtil.exportBase64(jasperPrint, response, fileName);
            }
            System.out.println("Report Created...");
            httpStatus = HttpStatus.OK;
        } catch (Exception e) {
            e.printStackTrace();
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        }
        return new ResponseEntity<>(response, httpStatus);
    }

    @Override
    public ResponseEntity getFormMEA06(EBillDataModel data, HttpServletResponse response, String formatType) {
        try {
            String fileName = "E-BillService_Eng";
            String logoPath = ResourceUtils.getFile(pathPrefix + "image/logo2MEA.png").getAbsolutePath();
            String filePath = ResourceUtils.getFile(pathPrefix + "templates/meaReport06_Eng.jrxml").getAbsolutePath();

            JRBeanCollectionDataSource jrBeanDataSource = new JRBeanCollectionDataSource(data.getEtServiceInvItems());

            JasperReport jasperReport = JasperCompileManager.compileReport(filePath);

            Map<String, Object> parameters = new HashMap<String, Object>();

            //Set Data List
            parameters.put("fileName", fileName);
            parameters.put("Logo", logoPath);
            parameters.put("meaAddress", data.getMeaAddress());
            parameters.put("billDate", data.getBillDate());
            parameters.put("notifNumRef", data.getNotifNumRef());
            parameters.put("installation", data.getInstallation());
            parameters.put("billNum", data.getBillNum());
            parameters.put("ca", data.getCa());
            parameters.put("partnerName", data.getPartnerName());
            parameters.put("partnerAddr", data.getPartnerAddr());
            parameters.put("premiseAddr", data.getPremiseAddr());
            parameters.put("noTiTypeEn", data.getNotiTypeEn());
            parameters.put("totalAmountExVat", data.getTotalAmountExVat());
            parameters.put("totalVatAmt", data.getTotalVatAmt());
            parameters.put("totalAmount", data.getTotalAmount());
            parameters.put("totalBathText", BahtText.getBahtTextByString(data.getTotalAmount().toString()));
            parameters.put("meaDistrict", data.getMeaDistrict());
            parameters.put("meaDistAddress", data.getMeaDistAddress());
            parameters.put("meaDistTel", data.getMeaDistTel());
            parameters.put("meaDistFax", data.getMeaDistFax());
            parameters.put("barCode", data.getBarCode());
            parameters.put("qrCode", data.getQrCode());
            parameters.put("eBillServiceEnData", jrBeanDataSource);

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, new JREmptyDataSource());

            if (formatType == "pdf") {
                ExportUtil.exportPDF(jasperPrint, response, fileName);
            } else if (formatType == "base64") {
                ExportUtil.exportBase64(jasperPrint, response, fileName);
            }
            System.out.println("Report Created...");
            httpStatus = HttpStatus.OK;
        } catch (Exception e) {
            e.printStackTrace();
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        }
        return new ResponseEntity<>(response, httpStatus);
    }

    @Override
    public ResponseEntity getFormMEA07(EBillDataModel data, HttpServletResponse response, String formatType) {
        try {
            String fileName = "ใบแจ้งค่าบริการใช้สิทธิบ้านจัดสรรคอนโด_NONCASH_THA";
            String logoPath = ResourceUtils.getFile(pathPrefix + "image/logo2MEA.png").getAbsolutePath();
            String filePath1 = ResourceUtils.getFile(pathPrefix + "templates/meaReport07_01.jrxml").getAbsolutePath();
            String filePath2 = ResourceUtils.getFile(pathPrefix + "templates/meaReport07_02.jrxml").getAbsolutePath();

            JRBeanCollectionDataSource jrBeanDataSource1 = new JRBeanCollectionDataSource(data.getEtServiceInvItems());
            JRBeanCollectionDataSource jrBeanDataSource2 = new JRBeanCollectionDataSource(data.getEtSecurInvItems());

            JasperReport jasperReport1 = JasperCompileManager.compileReport(filePath1);
            JasperReport jasperReport2 = JasperCompileManager.compileReport(filePath2);

            Map<String, Object> parameters = new HashMap<String, Object>();

            //Set Data List
            parameters.put("fileName", fileName);
            parameters.put("Logo", logoPath);
            parameters.put("meaAddress", data.getMeaAddress());
            parameters.put("billDate", data.getBillDate());
            parameters.put("notifNum", data.getNotifNum());
            parameters.put("webNum", data.getWebNum());
            parameters.put("partnerName", data.getPartnerName());
            parameters.put("premiseAddr", data.getPremiseAddr());
            parameters.put("notiType", data.getNotiType());
            parameters.put("totalAmountExVat", data.getTotalAmountExVat());
            parameters.put("totalVatAmt", data.getTotalVatAmt());
            parameters.put("totalAmount", data.getTotalAmount());
            parameters.put("totalBathText", BahtText.getBahtTextByString(data.getTotalAmount().toString()));
            parameters.put("meaDistrict", data.getMeaDistrict());
            parameters.put("meaDistAddress", data.getMeaDistAddress());
            parameters.put("meaDistTel", data.getMeaDistTel());
            parameters.put("meaDistFax", data.getMeaDistFax());
            parameters.put("barCode", data.getBarCode());
            parameters.put("qrCode", data.getQrCode());
            parameters.put("modelDataSource", jrBeanDataSource1);
            parameters.put("listDataSource", jrBeanDataSource2);

            JasperPrint jasperPrint1 = JasperFillManager.fillReport(jasperReport1, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint2 = JasperFillManager.fillReport(jasperReport2, parameters, new JREmptyDataSource());

            List Pages2 = jasperPrint2.getPages();

            for (int i = 0; i < Pages2.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages2.get(i);
                jasperPrint1.addPage(object);
            }
            if (formatType == "pdf") {
                ExportUtil.exportPDF(jasperPrint1, response, fileName);
            } else if (formatType == "base64") {
                ExportUtil.exportBase64(jasperPrint1, response, fileName);
            }
            System.out.println("Report Created...");
            httpStatus = HttpStatus.OK;
        } catch (Exception e) {
            e.printStackTrace();
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        }
        return new ResponseEntity<>(response, httpStatus);
    }

    @Override
    public ResponseEntity getFormMEA08(EBillDataModel data, HttpServletResponse response, String formatType) {
        try {
            String fileName = "ใบแจ้งค่าบริการใช้สิทธิบ้านจัดสรรคอนโด_NONCASH_ENG";
            String logoPath = ResourceUtils.getFile(pathPrefix + "image/logo2MEA.png").getAbsolutePath();
            String filePath1 = ResourceUtils.getFile(pathPrefix + "templates/meaReport08_01.jrxml").getAbsolutePath();
            String filePath2 = ResourceUtils.getFile(pathPrefix + "templates/meaReport08_02.jrxml").getAbsolutePath();

            JRBeanCollectionDataSource jrBeanDataSource1 = new JRBeanCollectionDataSource(data.getEtServiceInvItems());
            JRBeanCollectionDataSource jrBeanDataSource2 = new JRBeanCollectionDataSource(data.getEtSecurInvItems());

            JasperReport jasperReport1 = JasperCompileManager.compileReport(filePath1);
            JasperReport jasperReport2 = JasperCompileManager.compileReport(filePath2);

            Map<String, Object> parameters = new HashMap<String, Object>();

            //Set Data List
            parameters.put("fileName", fileName);
            parameters.put("Logo", logoPath);
            parameters.put("meaAddress", data.getMeaAddress());
            parameters.put("billDate", data.getBillDate());
            parameters.put("notifNum", data.getNotifNum());
            parameters.put("webNum", data.getWebNum());
            parameters.put("partnerName", data.getPartnerName());
            parameters.put("premiseAddr", data.getPremiseAddr());
            parameters.put("notiType", data.getNotiType());
            parameters.put("totalAmountExVat", data.getTotalAmountExVat());
            parameters.put("totalVatAmt", data.getTotalVatAmt());
            parameters.put("totalAmount", data.getTotalAmount());
            parameters.put("totalBathText", BahtText.getBahtTextByString(data.getTotalAmount().toString()));
            parameters.put("meaDistrict", data.getMeaDistrict());
            parameters.put("meaDistAddress", data.getMeaDistAddress());
            parameters.put("meaDistTel", data.getMeaDistTel());
            parameters.put("meaDistFax", data.getMeaDistFax());
            parameters.put("barCode", data.getBarCode());
            parameters.put("qrCode", data.getQrCode());
            parameters.put("modelDataSource", jrBeanDataSource1);
            parameters.put("listDataSource", jrBeanDataSource2);

            JasperPrint jasperPrint1 = JasperFillManager.fillReport(jasperReport1, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint2 = JasperFillManager.fillReport(jasperReport2, parameters, new JREmptyDataSource());

            List Pages2 = jasperPrint2.getPages();

            for (int i = 0; i < Pages2.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages2.get(i);
                jasperPrint1.addPage(object);
            }
            if (formatType == "pdf") {
                ExportUtil.exportPDF(jasperPrint1, response, fileName);
            } else if (formatType == "base64") {
                ExportUtil.exportBase64(jasperPrint1, response, fileName);
            }
            System.out.println("Report Created...");
            httpStatus = HttpStatus.OK;
        } catch (Exception e) {
            e.printStackTrace();
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        }
        return new ResponseEntity<>(response, httpStatus);
    }

    @Override
    public ResponseEntity getFormMEA09(EBillDataModel data, HttpServletResponse response, String formatType) {
        try {
            String fileName = "ใบแจ้งค่าบริการ_ใช้สิทธิบ้านจัดสรรคอนโด_CASH_THA";
            String logoPath = ResourceUtils.getFile(pathPrefix + "image/logo2MEA.png").getAbsolutePath();
            String filePath1 = ResourceUtils.getFile(pathPrefix + "templates/meaReport09_Tha1.jrxml").getAbsolutePath();
            String filePath2 = ResourceUtils.getFile(pathPrefix + "templates/meaReport09_Tha2.jrxml").getAbsolutePath();

            JRBeanCollectionDataSource jrBeanDataSource1 = new JRBeanCollectionDataSource(data.getEtServiceInvItems());
            JRBeanCollectionDataSource jrBeanDataSource2 = new JRBeanCollectionDataSource(data.getEtNotifInvItems());

            JasperReport jasperReport1 = JasperCompileManager.compileReport(filePath1);
            JasperReport jasperReport2 = JasperCompileManager.compileReport(filePath2);

            Map<String, Object> parameters = new HashMap<String, Object>();

            //Set Data List
            parameters.put("fileName", fileName);
            parameters.put("Logo", logoPath);
            parameters.put("meaAddress", data.getMeaAddress());
            parameters.put("billDate", data.getBillDate());
            parameters.put("notifNum", data.getNotifNum());
            parameters.put("webNum", data.getWebNum());
            parameters.put("partnerName", data.getPartnerName());
            parameters.put("premiseAddr", data.getPremiseAddr());
            parameters.put("notiType", data.getNotiType());
            parameters.put("totalAmountExVat", data.getTotalAmountExVat());
            parameters.put("totalVatAmt", data.getTotalVatAmt());
            parameters.put("totalAmount", data.getTotalAmount());
            parameters.put("totalBathText", BahtText.getBahtTextByString(data.getTotalAmount().toString()));
            parameters.put("meaDistrict", data.getMeaDistrict());
            parameters.put("meaDistAddress", data.getMeaDistAddress());
            parameters.put("meaDistTel", data.getMeaDistTel());
            parameters.put("meaDistFax", data.getMeaDistFax());
            parameters.put("barCode", data.getBarCode());
            parameters.put("qrCode", data.getQrCode());
            parameters.put("eBillCondoLandT1Data", jrBeanDataSource1);
            parameters.put("eBillCondoLandT2Data", jrBeanDataSource2);

            JasperPrint jasperPrint1 = JasperFillManager.fillReport(jasperReport1, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint2 = JasperFillManager.fillReport(jasperReport2, parameters, new JREmptyDataSource());

            List Pages2 = jasperPrint2.getPages();

            for (int i = 0; i < Pages2.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages2.get(i);
                jasperPrint1.addPage(object);
            }
            if (formatType == "pdf") {
                ExportUtil.exportPDF(jasperPrint1, response, fileName);
            } else if (formatType == "base64") {
                ExportUtil.exportBase64(jasperPrint1, response, fileName);
            }
            System.out.println("Report Created...");
            httpStatus = HttpStatus.OK;
        } catch (Exception e) {
            e.printStackTrace();
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        }
        return new ResponseEntity<>(response, httpStatus);
    }

    @Override
    public ResponseEntity getFormMEA10(EBillDataModel data, HttpServletResponse response, String formatType) {
        try {
            String fileName = "ใบแจ้งค่าบริการ_ใช้สิทธิบ้านจัดสรรคอนโด_CASH_THA";
            String logoPath = ResourceUtils.getFile(pathPrefix + "image/logo2MEA.png").getAbsolutePath();
            String filePath1 = ResourceUtils.getFile(pathPrefix + "templates/meaReport10_Eng1.jrxml").getAbsolutePath();
            String filePath2 = ResourceUtils.getFile(pathPrefix + "templates/meaReport10_Eng2.jrxml").getAbsolutePath();

            JRBeanCollectionDataSource jrBeanDataSource1 = new JRBeanCollectionDataSource(data.getEtServiceInvItems());
            JRBeanCollectionDataSource jrBeanDataSource2 = new JRBeanCollectionDataSource(data.getEtNotifInvItems());

            JasperReport jasperReport1 = JasperCompileManager.compileReport(filePath1);
            JasperReport jasperReport2 = JasperCompileManager.compileReport(filePath2);

            Map<String, Object> parameters = new HashMap<String, Object>();

            //Set Data List
            parameters.put("fileName", fileName);
            parameters.put("Logo", logoPath);
            parameters.put("meaAddress", data.getMeaAddress());
            parameters.put("billDate", data.getBillDate());
            parameters.put("notifNum", data.getNotifNum());
            parameters.put("webNum", data.getWebNum());
            parameters.put("partnerName", data.getPartnerName());
            parameters.put("premiseAddr", data.getPremiseAddr());
            parameters.put("notiType", data.getNotiType());
            parameters.put("totalAmountExVat", data.getTotalAmountExVat());
            parameters.put("totalVatAmt", data.getTotalVatAmt());
            parameters.put("totalAmount", data.getTotalAmount());
            parameters.put("totalBathText", BahtText.getBahtTextByString(data.getTotalAmount().toString()));
            parameters.put("meaDistrict", data.getMeaDistrict());
            parameters.put("meaDistAddress", data.getMeaDistAddress());
            parameters.put("meaDistTel", data.getMeaDistTel());
            parameters.put("meaDistFax", data.getMeaDistFax());
            parameters.put("barCode", data.getBarCode());
            parameters.put("qrCode", data.getQrCode());
            parameters.put("eBillCondoLandE1Data", jrBeanDataSource1);
            parameters.put("eBillCondoLandE2Data", jrBeanDataSource2);

            JasperPrint jasperPrint1 = JasperFillManager.fillReport(jasperReport1, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint2 = JasperFillManager.fillReport(jasperReport2, parameters, new JREmptyDataSource());

            List Pages2 = jasperPrint2.getPages();

            for (int i = 0; i < Pages2.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages2.get(i);
                jasperPrint1.addPage(object);
            }
            if (formatType == "pdf") {
                ExportUtil.exportPDF(jasperPrint1, response, fileName);
            } else if (formatType == "base64") {
                ExportUtil.exportBase64(jasperPrint1, response, fileName);
            }
            System.out.println("Report Created...");
            httpStatus = HttpStatus.OK;
        } catch (Exception e) {
            e.printStackTrace();
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        }
        return new ResponseEntity<>(response, httpStatus);
    }

    @Override
    public ResponseEntity getFormMEA11(EBillDataModel data, HttpServletResponse response, String formatType) {
        try {
            String fileName = "ใบแจ้งหนี้รวม";
            String logoPath = ResourceUtils.getFile(pathPrefix + "image/logo2MEA.png").getAbsolutePath();
            String filePath = ResourceUtils.getFile(pathPrefix + "templates/meaReport11_Tha.jrxml").getAbsolutePath();

            JRBeanCollectionDataSource jrBeanDataSource = new JRBeanCollectionDataSource(data.getCaServiceLists());

            JasperReport jasperReport = JasperCompileManager.compileReport(filePath);

            Map<String, Object> parameters = new HashMap<String, Object>();

            //Set Data List
            parameters.put("fileName", fileName);
            parameters.put("Logo", logoPath);
            parameters.put("meaAddress", data.getMeaAddress());
            parameters.put("billDate", data.getBillDate());
            parameters.put("notifNumRef", data.getNotifNumRef());
            parameters.put("billNum", data.getBillNum());
            parameters.put("partner", data.getPartner());
            parameters.put("partnerName", data.getPartnerName());
            parameters.put("partnerAddr", data.getPartnerAddr());
            parameters.put("premiseAddr", data.getPremiseAddr());
            parameters.put("notiType", data.getNotiType());
            parameters.put("totalAmountExVat", data.getTotalAmountExVat());
            parameters.put("totalVatAmt", data.getTotalVatAmt());
            parameters.put("totalAmount", data.getTotalAmount());
            parameters.put("totalBathText", BahtText.getBahtTextByString(data.getTotalAmount().toString()));
            parameters.put("barCode", data.getBarCode());
            parameters.put("qrCode", data.getQrCode());
            parameters.put("meaDistrict", data.getMeaDistrict());
            parameters.put("meaDistAddress", data.getMeaDistAddress());
            parameters.put("meaDistTel", data.getMeaDistTel());
            parameters.put("meaDistFax", data.getMeaDistFax());
            parameters.put("zisId", data.getZisId());
            parameters.put("totalSummaryData", jrBeanDataSource);

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, new JREmptyDataSource());

            if (formatType == "pdf") {
                ExportUtil.exportPDF(jasperPrint, response, fileName);
            } else if (formatType == "base64") {
                ExportUtil.exportBase64(jasperPrint, response, fileName);
            }
            System.out.println("Report Created...");
            httpStatus = HttpStatus.OK;
        } catch (Exception e) {
            e.printStackTrace();
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        }
        return new ResponseEntity<>(response, httpStatus);
    }

    @Override
    public ResponseEntity getFormMEA12(EBillDataModel data, HttpServletResponse response, String formatType) {
        try {
            String fileName = "หนังสือแจ้งค่าใช้จ่ายอาคารชุด";
            String logoPath = ResourceUtils.getFile(pathPrefix + "image/การไฟฟ้านครหลวง.png").getAbsolutePath();
            String filePath01 = ResourceUtils.getFile(pathPrefix + "templates/meaReport12_01.jrxml").getAbsolutePath();
            String filePath02 = ResourceUtils.getFile(pathPrefix + "templates/meaReport12_02.jrxml").getAbsolutePath();

            JRBeanCollectionDataSource jrBeanDataSource01 = new JRBeanCollectionDataSource(data.getDataListCondoModels());
            JRBeanCollectionDataSource jrBeanDataSource02 = new JRBeanCollectionDataSource(data.getCondoModelLists());
            JRBeanCollectionDataSource jrBeanDataSource03 = new JRBeanCollectionDataSource(data.getMeterTotalAmountModels());

            JasperReport jasperReport01 = JasperCompileManager.compileReport(filePath01);
            JasperReport jasperReport02 = JasperCompileManager.compileReport(filePath02);

            Map<String, Object> parameters = new HashMap<String, Object>();

            //Set Data List
            parameters.put("fileName", fileName);
            parameters.put("Logo", logoPath);
            parameters.put("docNo", data.getDocNo());
            parameters.put("meaAddress", data.getMeaAddress());
            parameters.put("date", data.getBillDate());
            parameters.put("subjectName", data.getSubjectName());
            parameters.put("subjectTo", data.getSubjectTo());
            parameters.put("ref1", data.getRef());
            parameters.put("receiveNo", data.getReceiveNo());
            parameters.put("attach", data.getAttach());
            parameters.put("refMessage1", data.getRefMessage1());
            parameters.put("refMessage2", data.getRefMessage2());
            parameters.put("detailList1", data.getDetailList1());
            parameters.put("detailList2", data.getDetailList2());
            parameters.put("amount1", data.getAmount1());
            parameters.put("amount2", data.getAmount2());
            parameters.put("totalAmount", data.getTotalAmount());
            parameters.put("totalBathText", BahtText.getBahtTextByString(data.getTotalAmount().toString()));
            parameters.put("priceUpToDate", data.getPriceUpToDate());
            parameters.put("refMessage3", data.getRefMessage3());
            parameters.put("meaDistrictName", data.getMeaDistrict());
            parameters.put("meaDistAddress", data.getMeaDistAddress());
            parameters.put("meaDistTel", data.getMeaDistTel());
            parameters.put("meaDistFax", data.getMeaDistFax());
            parameters.put("dateOfPublication", data.getDateOfPublication());
            parameters.put("mainSubjectNo", data.getMainSubjectNo());
            parameters.put("meaUserName", data.getMeaUserName());
            parameters.put("premiseInstall", data.getPremiseAddr());
            parameters.put("meterSize", data.getMeterSize());
            parameters.put("loadSize", data.getLoadSize());
            parameters.put("zisId", data.getZisId());
            parameters.put("reportData12_01", jrBeanDataSource01);
            parameters.put("reportData12_02", jrBeanDataSource02);
            parameters.put("dataSet2-12-2", jrBeanDataSource03);

            JasperPrint jasperPrint01 = JasperFillManager.fillReport(jasperReport01, parameters, new JREmptyDataSource());
            JasperPrint jasperPrint02 = JasperFillManager.fillReport(jasperReport02, parameters, new JREmptyDataSource());

            List Pages2 = jasperPrint02.getPages();

            for (int i = 0; i < Pages2.size(); i++) {
                JRPrintPage object = (JRPrintPage) Pages2.get(i);
                jasperPrint01.addPage(object);
            }
            if (formatType == "pdf") {
                ExportUtil.exportPDF(jasperPrint01, response, fileName);
            } else if (formatType == "base64") {
                ExportUtil.exportBase64(jasperPrint01, response, fileName);
            }
            System.out.println("Report Created...");
            httpStatus = HttpStatus.OK;
        } catch (Exception e) {
            e.printStackTrace();
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        }
        return new ResponseEntity<>(response, httpStatus);
    }

    @Override
    public ResponseEntity<HttpServletResponse> getFormOnlinePayment(PaymentModel data, HttpServletResponse response, String formatType) {
        try {
            String fileName = "billOnlinePayment";
            String logoPath1 = ResourceUtils.getFile(pathPrefix + "image/logo2MEA.png").getAbsolutePath();
            String logoPath2 = ResourceUtils.getFile(pathPrefix + "image/sv_active.png").getAbsolutePath();
            String filePath = ResourceUtils.getFile(prefix + "meaOnlinePayment.jrxml").getAbsolutePath();

            List<PaymentModel> lists = new ArrayList<>();
            lists.add(data);

            JRBeanCollectionDataSource jrBeanDataSource = new JRBeanCollectionDataSource(lists);

            JasperReport jasperReport = JasperCompileManager.compileReport(filePath);

            Map<String, Object> parameters = new HashMap<String, Object>();

            //Set Data List
            parameters.put("filename", fileName);
            parameters.put("Logo", logoPath1);
            parameters.put("CSLogo", logoPath2);
            parameters.put("formPaymentData", jrBeanDataSource);

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, new JREmptyDataSource());

            if (formatType == "pdf") {
                ExportUtil.exportPDF(jasperPrint, response, fileName);
            } else if (formatType == "base64") {
                ExportUtil.exportBase64(jasperPrint, response, fileName);
            }
            System.out.println("Report Created...");
            return new ResponseEntity<>(HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("HttpStatus.INTERNAL_SERVER_ERROR....");
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}