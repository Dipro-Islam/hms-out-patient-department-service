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
import javax.persistence.ForeignKey;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;


@Entity
@Table(name = "opd_telemedicine_entry_detail")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@Builder
public class TeleMedicineEntryDetail extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "telemedicine_entry_id", foreignKey = @ForeignKey(name = "opd_telemedicine_entry_detail_telemedicine_entry_id"))
  private TeleMedicineEntry teleMedicineEntry;

  @Column(name = "telemedicine_entry_id", insertable = false, updatable = false)
  private String telemedicineEntryId;

  @Column(name = "patient_name")
  private String patientName;

  @Column(name = "mobile_no")
  private String mobileNo;

  @Column(name = "gender_id")
  private String genderId;

  @Column(name = "gender_name")
  private String genderName;

  @Column(name = "age")
  private String age;

  @Column(name = "address")
  private String address;

  @Column(name = "duration")
  private String duration;

  @Column(name = "unit")
  private String unit;
}
