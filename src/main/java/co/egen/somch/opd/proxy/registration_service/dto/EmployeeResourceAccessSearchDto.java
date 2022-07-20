package co.egen.somch.opd.proxy.registration_service.dto;

import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class EmployeeResourceAccessSearchDto {
	
	private String searchTerm;
	
	private String employeeId;
	
	private String resourceId;
	
	@Enumerated(EnumType.STRING)
	private ResourceEnum resourceEnum;
	
	@Enumerated(EnumType.STRING)
	private ResourceWiseAccessEnum resourceWiseAccessEnum;
	
	private Integer page;
	private Integer size = 10;
}
