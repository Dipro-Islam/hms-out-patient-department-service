package co.egen.somch.opd.proxy.registration_service.dto;

import com.querydsl.core.annotations.QueryProjection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor
public class EmployeeDepartmentProjection {
	private String id;

  private String employeePkId;
	private String employeeId;
	private String emailPersonal;
	private String contactNumber;
	private String fullName;
	private String firstName;
	private String lastName;
	private String fatherName;
	private String motherName;

  private String departmentId;
  private String departmentName;

	@QueryProjection
  public EmployeeDepartmentProjection(String id, String employeePkId, String employeeId,
                                      String emailPersonal, String contactNumber,
                                      String fullName, String firstName, String lastName,
                                      String fatherName, String motherName,
                                      String departmentId, String departmentName) {
    this.id = id;
    this.employeePkId = employeePkId;
    this.employeeId = employeeId;
    this.emailPersonal = emailPersonal;
    this.contactNumber = contactNumber;
    this.fullName = fullName;
    this.firstName = firstName;
    this.lastName = lastName;
    this.fatherName = fatherName;
    this.motherName = motherName;

    this.departmentId = departmentId;
    this.departmentName = departmentName;
  }
}
