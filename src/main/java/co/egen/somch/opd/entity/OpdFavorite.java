package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.opd_service.FavoriteType;
import co.egen.somch.common.enums.opd_service.OpdLookupEnum;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;


@Entity
@Table(name = "opd_favorite")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class OpdFavorite extends Auditable {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

	@Column(name = "prescribed_by_id")
	private String prescribedById;

	@Column(name = "prescribed_by_name")
	private String prescribedByName;

	@Column(name = "user_input")
	private String userInput;
	@Column(name = "opd_lookup_detail_id")
	private String opdLookupDetailId;
	@Column(name = "opd_lookup_detail_name")
	private String opdLookupDetailName;
	@Column(name = "opd_lookup_detail_nc_id")
	private String opdLookupDetailNcId;

	@Column(name = "opd_lookup_enum_key")
	@Enumerated(EnumType.STRING)
	private OpdLookupEnum opdLookupEnumKey;

	@Column(name = "opd_lookup_enum_value")
	private String opdLookupEnumValue;

	@Column(name = "favorite_type", nullable = false)
	@Enumerated(EnumType.STRING)
	private FavoriteType favoriteType;

	@Column(name = "duration")
	private Integer duration;
	
	@Column(name = "duration_unit_id")
	private String durationUnitId;  //from lookup detail
	
	@Column(name = "duration_unit_name")
	private String durationUnitName; //from lookup detail
	
	@Column(name = "department_id")
	private String departmentId;
	
	@Column(name = "department_name")
	private String departmentName;

}
