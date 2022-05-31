package co.egen.somch.opd.proxy.registration_service.dto;

import lombok.*;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor
@AllArgsConstructor
public class RoomDto {

  private String id;
  private String name;
  private String description;
  private Integer capacity;
  private String size;

  private String floorId;
  private String floorName;
  private String buildingId;
  private String buildingName;
}
