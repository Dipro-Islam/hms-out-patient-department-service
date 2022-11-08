package co.egen.somch.opd.proxy.registration_service.dto;

import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import lombok.*;
import lombok.experimental.Accessors;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class EmployeeResourceWiseAccessSearchDto {
	
	private String searchTerm;
	
	private String employeeId;
	private List<String> employeeIdList;

	private String resourceId;
	private List<String> resourceIdList;

	@Enumerated(EnumType.STRING)
	private ResourceEnum resourceEnumKey;
	private String resourceEnumValue;

	@Enumerated(EnumType.STRING)
	private ResourceWiseAccessEnum resourceWiseAccessEnumKey;
	private List<ResourceWiseAccessEnum> resourceWiseAccessEnumKeyList;

	private String resourceWiseAccessEnumValue;
	private Boolean isDefault;
	
	private Integer page;
	private Integer size = 10;
}
