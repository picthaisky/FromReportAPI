package com.dev.report.controllers;

import com.dev.report.models.EBillDataModel;
import com.dev.report.models.PaymentModel;
import com.dev.report.services.IFormService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/exportBase64")
public class Base64Controller {
    @Autowired
    private IFormService formService;
    String formatType;
    @GetMapping(value = "/report01", consumes = MediaType.ALL_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<EBillDataModel> getReport01(@RequestBody EBillDataModel data, HttpServletResponse response) throws Exception {
        formatType = "base64";
        return formService.getFormMEA01(data, response, formatType);
    }

    @GetMapping(value = "/major")
    public void getFormMajor(@RequestBody EBillDataModel data, HttpServletResponse response) {
        try {
            formatType = "base64";
            formService.getFormMEAMajor(data, response, formatType);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @GetMapping(value = "/minor")
    public void getFormMinor(@RequestBody EBillDataModel data, HttpServletResponse response) {
        try {
            formatType = "base64";
            formService.getFormMEAMinor(data, response, formatType);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @GetMapping(value = "/minor_major")
    public void getFormMinorMajor(@RequestBody EBillDataModel data, HttpServletResponse response) {
        try {
            formatType = "base64";
            formService.getFormMEAMinorMajor(data, response, formatType);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @GetMapping(value = "/minor_major_ev")
    public void getFormMiMaEvNew2(@RequestBody EBillDataModel data, HttpServletResponse response) {
        try {
            formatType = "base64";
            formService.getFormMEAMiMaEvNew2(data, response, formatType);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @GetMapping(value = "/major_cust_ev_new")
    public void getFormMaCustEvNew2(@RequestBody EBillDataModel data, HttpServletResponse response) {
        try {
            formatType = "base64";
            formService.getFormMEAMaCustEvNew2(data, response, formatType);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @GetMapping(value = "/report04")
    public void getReport04(@RequestBody EBillDataModel data, HttpServletResponse response) {
        try {
            formatType = "base64";
            formService.getFormMEA04(data, response, formatType);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @GetMapping(value = "/report05")
    public void getReport05(@RequestBody EBillDataModel data, HttpServletResponse response) {
        try {
            formatType = "base64";
            formService.getFormMEA05(data, response, formatType);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @GetMapping(value = "/report06")
    public void getReport06(@RequestBody EBillDataModel data, HttpServletResponse response) {
        try {
            formatType = "base64";
            formService.getFormMEA06(data, response, formatType);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @GetMapping(value = "/report07")
    @ResponseBody
    public void getReport07(@RequestBody EBillDataModel data, HttpServletResponse response) {
        try {
            formatType = "base64";
            formService.getFormMEA07(data, response, formatType);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @GetMapping(value = "/report08")
    public void getReport08(@RequestBody EBillDataModel data, HttpServletResponse response) {
        try {
            formatType = "base64";
            formService.getFormMEA08(data, response, formatType);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @GetMapping(value = "/report09")
    public void getReport09(@RequestBody EBillDataModel data, HttpServletResponse response) {
        try {
            formatType = "base64";
            formService.getFormMEA09(data, response, formatType);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @GetMapping(value = "/report10")
    public void getReport10(@RequestBody EBillDataModel data, HttpServletResponse response) {
        try {
            formatType = "base64";
            formService.getFormMEA10(data, response, formatType);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @GetMapping(value = "/report11")
    public void getReport11(@RequestBody EBillDataModel data, HttpServletResponse response) {
        try {
            formatType = "base64";
            formService.getFormMEA11(data, response, formatType);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @GetMapping(value = "/report12")
    public void getReport12(@RequestBody EBillDataModel data, HttpServletResponse response) {
        try {
            formatType = "base64";
            formService.getFormMEA12(data, response, formatType);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @GetMapping(value = "/onlinePayment", consumes = MediaType.ALL_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PaymentModel> getFormPaymentReport(@RequestBody PaymentModel data, HttpServletResponse response) throws Exception {
        formatType = "base64";
        return formService.getFormOnlinePayment(data, response, formatType);
    }

}
