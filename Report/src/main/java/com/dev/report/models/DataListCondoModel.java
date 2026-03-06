package com.dev.report.models;

import lombok.Data;

@Data
public class DataListCondoModel {
    private int id;
    private String docNo;
    private String meaAddress;
    private String date;
    private String subjectName;
    private String subjectTo;
    private String ref;
    private String receiveNo;
    private String attach;
    private String refMessage1;
    private String refMessage2;
    private String detailList1;
    private String detailList2;
    private Double amount1;
    private Double amount2;
    private Double totalAmount;
    private String totalBathText;
    private String priceUpToDate;
    private String refMessage3;
    private String meaDistrictName;
    private String meaDistAddress;
    private String meaDistTel;
    private String meaDistFax;
    private String zisId;
}
