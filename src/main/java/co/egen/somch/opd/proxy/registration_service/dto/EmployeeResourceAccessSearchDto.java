package co.egen.somch.opd.proxy.registration_service.dto;

import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class EmployeeResourceAccessSearchDto {
	
	private String searchTerm;
	
	private String employeeId;
	private List<String> employeeIdList;
	
	private String resourceId;
	private List<String> resourceIdList;

	@Enumerated(EnumType.STRING)
	private ResourceEnum resourceEnum;
	
	@Enumerated(EnumType.STRING)
	private ResourceWiseAccessEnum resourceWiseAccessEnum;
	
	private Integer page;
	private Integer size = 10;
}
