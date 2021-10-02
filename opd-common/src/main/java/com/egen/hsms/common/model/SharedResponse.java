package com.egen.hsms.common.model;

import org.springframework.http.HttpStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
public class SharedResponse {

    private int status;
    private String message = "";
    private boolean valid;
    private Object response;
    private Integer totalPages;
    private Long totalRecords;
    
    public SharedResponse(boolean valid, int status, String message) {
        this.valid = valid;
        this.status = status;
        this.message = message;
    }
    
    public static final SharedResponse INTERNAL_SERVER_ERROR = new SharedResponse(Boolean.FALSE,
            HttpStatus.INTERNAL_SERVER_ERROR.value(), HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
    
}
