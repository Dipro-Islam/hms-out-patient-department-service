package co.egen.somch.opd.controller.response_dto;

import co.egen.somch.common.enums.opd_service.OpdLookupEnum;
import lombok.Data;

import java.util.List;

@Data
public class OpdLookupDetailByLookupEnumResponse<T> {
	
	// GENDER
	private OpdLookupEnum key;
	
	// [{id:1, name:"male"},{id:2, name:"female"}]
	private List<T> list;
	
}
