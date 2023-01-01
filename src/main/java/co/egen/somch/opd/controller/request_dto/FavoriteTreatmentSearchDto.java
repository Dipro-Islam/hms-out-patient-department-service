package co.egen.somch.opd.controller.request_dto;


import co.egen.somch.common.dto.SearchDto;
import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class FavoriteTreatmentSearchDto extends SearchDto {
    private String id;
    private String prescribedById;
    private String prescribedByName;
    private String departmentId;
    private String departmentName;
}
