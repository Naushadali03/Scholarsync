package com.scholarsync.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponse {
    private long id;
    private String firstName;
	private String lastName;
	private String studentAddress;
	private String studentEmail;
	private String studenttMobileNumber;
	private String stream;
    private String batchId;
}
