package co.egen.somch.opd.entity;


import co.egen.somch.common.enums.opd_service.InOutStatus;
import co.egen.somch.common.enums.opd_service.TicketStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_doctor_room_inout_log")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class DoctorRoomLog extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  //todo this user_id will be employee id
/*  @Column(name = "user_id")
  private String userId;*/

  @Column(name = "employee_id")
  private String employeeId;

  @Column(name = "room_id")
  private String roomId;

  @Column(name = "room_name")
  private String roomName;

  @Column(name = "department_id")
  private String departmentId;

  @Column(name = "department_name")
  private String departmentName;

  @Column(name = "inout_status")
  @Enumerated(EnumType.STRING)
  private InOutStatus inoutStatus;
}

