package com.egen.hsms.common.model;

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
    
}
