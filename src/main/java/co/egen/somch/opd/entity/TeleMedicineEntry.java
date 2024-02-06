package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import java.time.LocalDate;
import java.util.List;


@Entity
@Table(name = "opd_telemedicine_entry")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@Builder
public class TeleMedicineEntry extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "telemedicine_date")
  private LocalDate telemedicineDate;

  @Column(name = "doctor_id")
  private String doctorId;

  @Column(name = "doctor_name")
  private String doctorName;

  @Column(name = "health_complex_name")
  private String healthComplexName;

  @OneToMany(mappedBy = "teleMedicineEntry", fetch = FetchType.LAZY)
  private List<TeleMedicineEntryDetail> teleMedicineEntryDetailList;
  
}
