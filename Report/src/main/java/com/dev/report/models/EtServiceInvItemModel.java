package com.dev.report.models;

import lombok.Data;

@Data
public class EtServiceInvItemModel {
    private String itemDes; //รายการ
    private Double amountExVat; //จำนวนเงินก่อนภาษี
    private Double vatAmt; //ภาษีมูลค่าเพิ่ม
    private Double amountInVat; //จำนวนเงิน

}
