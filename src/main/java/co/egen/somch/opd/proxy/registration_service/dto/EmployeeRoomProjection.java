package co.egen.somch.opd.proxy.registration_service.dto;

import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import com.querydsl.core.annotations.QueryProjection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
public class EmployeeRoomProjection {
  private String employeeResourceAccessId;

  private String employeeId;
  private String employeeNcId;
  private String emailPersonal;
  private String contactNumber;
  private String fullName;
  private String firstName;
  private String lastName;
  private String fatherName;
  private String motherName;
  @Enumerated(EnumType.STRING)
  private EmployeeTypeEnum employeeTypeEnumKey;

  private String roomId;
  private String name;
  private String description;
  private Integer capacity;
  private String roomSize;
  private String floorName;

  private String resourceWiseAccessEnumKey;
  private String resourceWiseAccessEnumValue;

  @QueryProjection
  public EmployeeRoomProjection(String employeeResourceAccessId, String employeeId, String employeeNcId, String emailPersonal,
                                String contactNumber, String fullName, String firstName, String lastName, String fatherName,
                                String motherName, EmployeeTypeEnum employeeTypeEnumKey, String roomId, String name,
                                String description, Integer capacity, String roomSize, String floorName,
                                String resourceWiseAccessEnumKey, String resourceWiseAccessEnumValue) {
    this.employeeResourceAccessId = employeeResourceAccessId;
    this.employeeId = employeeId;
    this.employeeNcId = employeeNcId;
    this.emailPersonal = emailPersonal;
    this.contactNumber = contactNumber;
    this.fullName = fullName;
    this.firstName = firstName;
    this.lastName = lastName;
    this.fatherName = fatherName;
    this.motherName = motherName;
    this.employeeTypeEnumKey = employeeTypeEnumKey;
    this.roomId = roomId;
    this.name = name;
    this.description = description;
    this.capacity = capacity;
    this.roomSize = roomSize;
    this.floorName = floorName;
    this.resourceWiseAccessEnumKey = resourceWiseAccessEnumKey;
    this.resourceWiseAccessEnumValue = resourceWiseAccessEnumValue;
  }
}
