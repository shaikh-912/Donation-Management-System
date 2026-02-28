package com.DMS.Project.Config.Form;

import org.springframework.web.multipart.MultipartFile;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class NeedyForm {

    private String title;
    private String description;
    private Double amount;
    private String category;
    private MultipartFile proofFile;
    private String upiID;
    private String upiHolderName; 

    private String accountHolderName;
    private String bankName;
    private String accountNumber;
    private String ifscCode;
}
