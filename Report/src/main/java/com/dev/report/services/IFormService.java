package com.dev.report.services;

import com.dev.report.models.EBillDataModel;
import com.dev.report.models.PaymentModel;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;

public interface IFormService {
    ResponseEntity getFormMEA01(EBillDataModel data, HttpServletResponse response, String formatType);

    ResponseEntity getFormMEAMajor(EBillDataModel data, HttpServletResponse response, String formatType);

    ResponseEntity getFormMEAMinor(EBillDataModel data, HttpServletResponse response, String formatType);

    ResponseEntity getFormMEAMinorMajor(EBillDataModel data, HttpServletResponse response, String formatType);

    ResponseEntity getFormMEAMiMaEvNew2(EBillDataModel data, HttpServletResponse response, String formatType);

    ResponseEntity getFormMEAMaCustEvNew2(EBillDataModel data, HttpServletResponse response, String formatType);

    ResponseEntity getFormMEA04(EBillDataModel data, HttpServletResponse response, String formatType);

    ResponseEntity getFormMEA05(EBillDataModel data, HttpServletResponse response, String formatType);

    ResponseEntity getFormMEA06(EBillDataModel data, HttpServletResponse response, String formatType);

    ResponseEntity getFormMEA07(EBillDataModel data, HttpServletResponse response, String formatType);

    ResponseEntity getFormMEA08(EBillDataModel data, HttpServletResponse response, String formatType);

    ResponseEntity getFormMEA09(EBillDataModel data, HttpServletResponse response, String formatType);

    ResponseEntity getFormMEA10(EBillDataModel data, HttpServletResponse response, String formatType);

    ResponseEntity getFormMEA11(EBillDataModel data, HttpServletResponse response, String formatType);

    ResponseEntity getFormMEA12(EBillDataModel data, HttpServletResponse response, String formatType);

    ResponseEntity getFormOnlinePayment(PaymentModel data, HttpServletResponse response, String formatType);
}
