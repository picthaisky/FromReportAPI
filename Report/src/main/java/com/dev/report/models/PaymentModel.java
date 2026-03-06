package com.dev.report.models;

import lombok.Data;

@Data
public class PaymentModel {
    //private Integer id;
    private String caNo;
    private Double money;
    private String dateTimes;
    private String barCode;
    private String qrCode;
    //private String BarCode9;

}
