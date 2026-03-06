package com.dev.report.models;

import lombok.*;

import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class EBillDataModel {
    private Integer eBillId;
    private String meaAddress; //ชื่อที่อยู่สำนักงานเขต
    private String billDate; //วันที่
    private String notifNum; //เลขรับเรื่องหลัก
    private String notifNumRef; //เลขรับ
    private String webNum; //เลขอ้างอิงการขอใช้บริการ
    private String billNum; //เลขที่เอกสาร
    private String ca; //บัญชีแสดงสัญญา
    private String partner; //คู่ค้าทางธุรกิจ
    private String partnerName; //ชื่อ
    private String partnerAddr; //ที่อยู่
    private String premiseAddr; //สถานที่ใช้ไฟฟ้า
    private String notiType; //ประเภทการใช้ไฟฟ้า
    private String notiTypeTh; //ประเภทการใช้ไฟฟ้า
    private String notiTypeEn; //ประเภทการใช้ไฟฟ้า
    private String installation; //หมายเลขเครื่องวัด
    private Double totalAmountExVat; //จำนวนเงินก่อนภาษีมูลค่าเพิ่ม
    private Double totalVatAmt; //รวมภาษีมูลค่าเพิ่ม
    private Double totalAmount;//รวมเงินทั้งสิ้น (บาท)
    private String totalBathText; //BahtText.getBahtTextByString($P{totalBathText}.toString())
    private String meaDistrict;//หน่วยงานการไฟฟ้าเขต
    private String meaDistAddress; //เลขที่อยู่การไฟฟ้าเขต
    private String meaDistTel; //เบอร์โทรการไฟฟ้าเขต
    private String meaDistFax; //
    private String barCode;
    private String qrCode;
    private String ref;
    private Integer countNum;
    private Integer invlNum; //เลขที่ใบแจ้งหนี้รวม
    private Double totalServiceFee;
    private Double totalSecFee;
    private String zisId;
    private String docNo;
    private String subjectName;
    private String subjectTo;
    private String receiveNo;
    private String attach;
    private String refMessage1;
    private String refMessage2;
    private String detailList1;
    private String detailList2;
    private Double amount1;
    private Double amount2;
    private String priceUpToDate;
    private String refMessage3;
    private String dateOfPublication;
    private String mainSubjectNo;
    private String meaUserName;
    private String meterSize;
    private String loadSize;
    private String maturityDate;
    private String lgAmount;
    private String underValue;
    private String requesterName;
    private String requesterTaxID;
    private String money01;
    private String money02;
    private String dateAt;
    private String meaArea;
    private String tel01;
    private String tel02;
    private String lgDescription4;
    private String install02Ev;
    private String meaAuth01Ev;
    private String bpNameEv;
    private String stdAddrEv;
    private String authPer02Ev;
    private String position;
    private String evFlag;
    private String zAuth;
    private String plantAuth;
    private String copyTxt;
    private String copyTxtEv;
    private String qmNum;
    private String contract;
    private String plant;
    private String sysDate;
    private String authPer01;
    private String authPer02;
    private String bpName;
    private String meaAddr;
    private String bpAge;
    private String bpAgeC;
    private String stdAddr;
    private String stdAddr01;
    private String stdAddr02;
    private String install;
    private String install02;
    private String serAddr;
    private String serAddr01;
    private String serAddr02;
    private String meaAuth01;
    private String meaAuth02;
    private String orderNo;
    private String dateB;
    private String dateBC;
    private String idNumber;
    private String otgrp;
    private String oteil;
    private String meterTypr;
    private String securityTxt;
    private String securityType;
    private String securityAmount;
    private String securitySpellingAmount;
    private String tel;
    private String fax;
    private String securityAmountC;
    private String qmGrp;
    private String qmCod;
    private String dateEv1;
    private String monthEv1;
    private String yearEv1;
    private String installEv;
    private String installEv1;
    private String installEv2;
    private String bpNameEv1;
    private String bpNameEv2;
    private String authPerEv;
    private String authPer01Ev;
    private String authPer02Ev2;
    private String meaAuth02Ev;
    private String meaAuth02Ev2;
    private String meaAuthEv;
    private String meaAuthEv01;
    private String gvDate;
    private String gvMonth;
    private String gvYear;
    private String gvIsoCode;

    private List<EtServiceInvItemModel> etServiceInvItems; //ET_SERVICE_INV_ITEM
    private List<EtSecurInvItem> etSecurInvItems;
    private List<EtNotifInvItem> etNotifInvItems;
    private List<CaServiceModel> caServiceLists;
    private List<Report01> report01Lists;
    private List<Report04> report04Lists;
    private List<DataListCondoModel> dataListCondoModels;
    private List<ServiceListCondoModel> condoModelLists;
    private List<MeterTotalAmountModel> meterTotalAmountModels;
}
