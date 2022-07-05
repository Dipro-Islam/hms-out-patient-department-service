package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.opd_service.FavoriteType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;


@Entity
@Table(name = "opd_favorite")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class Favorite extends Auditable {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	
	@Column(name = "favourite_item_id")
	private String favouriteItemId; //lookup
	
	@Column(name = "favourite_item_name")
	private String favouriteItemName;//lookup

	@Column(name = "opd_lookup_detail_nc_id")
	private String opdLookupDetailNcId; //lookupDetail

	@Column(name = "duration")
	private Integer duration;
	
	@Column(name = "duration_unit_id")
	private String durationUnitId; //lookup
	
	@Column(name = "duration_unit_name")
	private String durationUnitName; //lookup
	
	@Column(name = "doctor_id")
	private String doctorId;
	
	@Column(name = "department_id")
	private String departmentId;
	
	@Column(name = "department_name")
	private String departmentName;
	
	@Column(name = "favorite_type", nullable = false)
	@Enumerated(EnumType.STRING)
	private FavoriteType favoriteType;
	
}
