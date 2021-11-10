package com.egen.hsms.opd.dto;
import lombok.Data;
import javax.validation.constraints.NotEmpty;

@Data
public class SampleDTO {

    private Long sampleId;
    @NotEmpty
    private String sampleUid;
    @NotEmpty
    private String sampleName;
    private Integer status;


}
