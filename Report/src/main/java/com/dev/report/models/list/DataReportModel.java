package com.dev.report.models.list;

import com.dev.report.models.*;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class DataReportModel{

   private String fromDate;
   private String toDate;
   private List<ServiceRequestStatistics> serviceRequestStatistics;

}
