package co.egen.somch.opd.proxy.registration_service.dto;


import com.querydsl.core.annotations.QueryProjection;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
public class DepartmentRoomProjection {
  private String id;

  private String departmentId;
  private String departmentName;

  private String roomId;
  private String roomName;
  private String description;
  private Integer capacity;
  private String size;
  private String floorName;

  @QueryProjection
  public DepartmentRoomProjection(String id, String departmentId, String departmentName,
                                  String roomId, String roomName, String description,
                                  Integer capacity, String size, String floorName) {
    this.id = id;
    this.departmentId = departmentId;
    this.departmentName = departmentName;
    this.roomId = roomId;
    this.roomName = roomName;
    this.description = description;
    this.capacity = capacity;
    this.size = size;
    this.floorName = floorName;
  }

  @QueryProjection
  public DepartmentRoomProjection(String departmentId, String departmentName,
                                  String roomId, String roomName, String description,
                                  Integer capacity, String size, String floorName) {
    this.departmentId = departmentId;
    this.departmentName = departmentName;
    this.roomId = roomId;
    this.roomName = roomName;
    this.description = description;
    this.capacity = capacity;
    this.size = size;
    this.floorName = floorName;
  }
}
