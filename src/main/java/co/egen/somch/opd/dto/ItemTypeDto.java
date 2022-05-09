package co.egen.somch.opd.dto;

import co.egen.somch.opd.entity.ItemType;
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
public class ItemTypeDto {
  private String id;
  private ItemTypeDto parentItemTypeDto;
  private String parentId;
  private String name;
  private Integer serialNo;
}
