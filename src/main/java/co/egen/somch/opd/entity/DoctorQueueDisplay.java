package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.opd_service.FavoriteType;
import co.egen.somch.common.enums.opd_service.OpdLookupEnum;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;


@Entity
@Table(name = "opd_doctor_queue_display")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class DoctorQueueDisplay extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "doctor_computer_ip")
  private String doctorComputerIp;

  @Column(name = "doctor_id",unique = true)
  private String doctorId;

  @Column(name = "doctor_name")
  private String doctorName;

  @Column(name = "queue_display_id")
  private String queueDisplayId;

  @Column(name = "queue_display_name")
  private String queueDisplayName;

  @Column(name = "room_id")
  private String roomId;

  @Column(name = "room_name")
  private String roomName;

  @Column(name = "patient_id")
  private String patientId;

  @Column(name = "patient_name")
  private String patientName;

  @Column(name = "current_serial_id")
  private String currentSerialId;

  @Column(name = "next_serial_id")
  private String nextSerialId;

  @Column(name = "recalled_current_serial_id")
  private Boolean recalledCurrentSerialId=false;

  public DoctorQueueDisplay(String id) {
    this.id = id;
  }
}
