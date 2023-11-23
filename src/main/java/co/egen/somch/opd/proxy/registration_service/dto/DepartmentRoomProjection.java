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

  private Boolean opd;
  private Boolean ipd;
  private Boolean dental;
  private Boolean eye;
  private Boolean emergency;
  private Boolean therapy;

  private Boolean radiology;
  private Boolean pathology;
  private Boolean laboratory;
  private Boolean bloodBank;
  private Boolean ot;
  private Boolean icu;
  private Boolean gynecology;

  private Boolean telemedicine;
  private Boolean other;

  private Boolean defaultFlag;

  private String roomId;
  private String roomName;
  private String description;
  private Integer capacity;
  private String size;
  private String floorName;

  @QueryProjection

  public DepartmentRoomProjection(String id, String departmentId, String departmentName, Boolean opd, Boolean ipd, Boolean dental,
                                  Boolean eye, Boolean emergency, Boolean therapy, Boolean radiology, Boolean pathology, Boolean laboratory,
                                  Boolean bloodBank, Boolean ot, Boolean icu, Boolean gynecology, Boolean telemedicine, Boolean other, Boolean defaultFlag,
                                  String roomId, String roomName, String description, Integer capacity, String size, String floorName) {
    this.id = id;
    this.departmentId = departmentId;
    this.departmentName = departmentName;
    this.opd = opd;
    this.ipd = ipd;
    this.dental = dental;
    this.eye = eye;
    this.emergency = emergency;
    this.therapy = therapy;
    this.radiology = radiology;
    this.pathology = pathology;
    this.laboratory = laboratory;
    this.bloodBank = bloodBank;
    this.ot = ot;
    this.icu = icu;
    this.gynecology = gynecology;
    this.telemedicine = telemedicine;
    this.other = other;
    this.defaultFlag = defaultFlag;
    this.roomId = roomId;
    this.roomName = roomName;
    this.description = description;
    this.capacity = capacity;
    this.size = size;
    this.floorName = floorName;
  }
}
