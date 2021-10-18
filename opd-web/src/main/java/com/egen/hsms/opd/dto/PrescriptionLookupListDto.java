package com.egen.hsms.opd.dto;

import com.egen.hsms.opd.entity.PrescriptionLookup;
<<<<<<< Updated upstream

=======
>>>>>>> Stashed changes
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class PrescriptionLookupListDto {

    private Long id;
    private String lookupListName;
    private String lookupListDesc;
    private Long lookupId;
    PrescriptionLookup prescriptionLookup;
    private Long lookupListParentId;
    private Integer serialNo;
    private Integer defaultInd;
    private Integer status;
}
