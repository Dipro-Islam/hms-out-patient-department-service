package co.egen.somch.opd.controller.request_dto;

import lombok.*;
import co.egen.somch.common.dto.SearchDto;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FavoriteSetupSearchDto extends SearchDto {
  private String name;
  private String departmentId;
  private String departmentName;
  private String doctorId;
  private String favouriteItemId;
  private String favouriteValue;
  private String brandNameId;
  private String dosage;
  private String duration;
  private String medicineInstruction;
  private String route;
  private Boolean continueIndicator;
  private Double itemQuantity;
  private String strength;
  private String brandNameUniqueId;
  private String lookupId;
  private Integer departmentStatus;
  private String genericBarcode;
}
