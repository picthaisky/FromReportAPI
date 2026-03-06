package com.dev.report.models;

import lombok.Data;

@Data
public class ServiceListCondoModel {
    private int id;
    private String building;
    private String floor;
    private String zone;
    private String room;
    private String meterSize;
    private Double alreadyPaid;
    private Double secFees;
}
