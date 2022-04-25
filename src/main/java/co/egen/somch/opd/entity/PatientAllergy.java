package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_patient_allergy")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PatientAllergy extends Auditable {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

/*  patient_id
  date_of_allergies
  doctor_id
  prescription_id
  allergie_id
  allergies_name
  allergies_severity_id
  allergies_severity_text*/


  @Column(name = "severity_text")
  private String severityDetail;

  @Column(name = "remarks")
  private String remarks;

}
