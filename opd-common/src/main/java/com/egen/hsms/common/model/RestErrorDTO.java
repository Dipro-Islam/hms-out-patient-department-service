package com.egen.hsms.common.model;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter @NoArgsConstructor @ToString
public class RestErrorDTO {
    
    private String exception;
    
    private String path;

    private String error;
    
    private String message;
    
    private String timestamp;
    
    private String status;

}