package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;


@Entity
@Table(name = "opd_packtype_map_with_dose")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PackTypeMapWithDose extends Auditable {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	
	@Column(name = "lookuplist_dose_id")
	private String lookuplistDoseId;
	
	@Column(name = "lookuplist_packtype_id")
	private String lookupListPackTypeId;
	
	@Column(name = "serial_no")
	private Integer serialNo;
	
	
}
