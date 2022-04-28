package co.egen.somch.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class FavoriteSetupDto {
  private String id;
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
  private String brand_name_unique_id;
  private String lookupId;
  private Integer departmentStatus;
  private String genericBarcode;
}
