package com.scholarsync.response;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BatchResponse {
    private String id;
    private String batchName;
    private String courseName;
    private Date startDate;
    private String trainerName;
}
