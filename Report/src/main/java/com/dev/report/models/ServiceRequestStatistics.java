package com.dev.report.models;

import lombok.*;

@Data
public class ServiceRequestStatistics {
    private String year; //ปี
    private String month; //เดือน
    private String codeFkh; //รหัสฟข.
    private String fkh; //ฟข.
    private String serviceType; //ประเภทบริการ
    private String individualMea; //บุคคลธรรมดา
    private String individualSap; //บุคคลธรรมดา
    private String juristicPersonMea; //นิติบุคคล
    private String juristicPersonSap; //นิติบุคคล
    private String totalMea; //รวม
    private String totalSap; //รวม
}
