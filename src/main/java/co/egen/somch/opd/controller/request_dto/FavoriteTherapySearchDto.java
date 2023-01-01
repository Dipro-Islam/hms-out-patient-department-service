package co.egen.somch.opd.controller.request_dto;


import co.egen.somch.common.dto.SearchDto;
import lombok.*;
import lombok.experimental.Accessors;

import javax.persistence.Column;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class FavoriteTherapySearchDto extends SearchDto {

    private String id;

    private String userInput;
    private String opdLookupDetailId;
    private String opdLookupDetailName;
    private String opdLookupDetailNcId;

    private Double durationForTherapy;

    private String durationUnitIdForTherapy;  //lookup

    private String durationUnitNameForTherapy;  //lookup

    private Double durationForSession;

    private String durationUnitIdForSession; //lookup

    private String durationUnitNameForSession; //lookup

    private Integer numberOfSession;

    private String prescribedById;
    private String prescribedByName;

    private String departmentId;

    private String departmentName;
}
