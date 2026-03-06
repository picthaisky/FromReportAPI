package com.dev.report.models;

import lombok.*;

@Data
public class CaServiceModel {
    private String refNum; //refNumber เลขอ้างอิง
    private String ca; //caNumber บัญชีแสดงสัญญา
    private String itemDes; //serviceList;รายการ
    private Integer quantity; //quantity;จำนวน
    private Double perAmount; //unitPrice;ราคาต่อหน่วย
    private Double amount; //amount;จำนวนเงิน

}
