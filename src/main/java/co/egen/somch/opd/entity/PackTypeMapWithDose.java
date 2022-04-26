package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;


@Entity
@Table(name = "opd_pack_type_map_with_dose")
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

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "opd_lookup_detail_dose_id",
			foreignKey = @ForeignKey(name = "fk_opd_pack_type_map_with_dose_disease_opd_lookup_detail_dose_id"))
	private OpdLookupDetail opdLookupDetailDose;

	@Column(name = "opd_lookup_detail_dose_id", insertable = false, updatable = false)
	private String opdLookupDetailDoseId;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "opd_lookup_detail_pack_type_id",
			foreignKey = @ForeignKey(name = "fk_opd_pack_type_map_with_dose_disease_opd_lookup_detail_pack_type_id"))
	private OpdLookupDetail opdLookupDetailPackType;

	@Column(name = "opd_lookup_detail_pack_type_id", insertable = false, updatable = false)
	private String opdLookupDetailPackTypeId;
	
	@Column(name = "serial_no")
	private Integer serialNo;
	
	
}
